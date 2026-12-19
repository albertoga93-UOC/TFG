
import { useState, useEffect } from 'react'
import Header from '../components/Header'
import Footer from '../components/Footer.jsx'
import './Home.css'
import FacilityCard from "../components/FacilityCard.jsx";
import API_URL from "../services/api.js";

function Home() {

    const [sport, setSport] = useState('')
    const [city, setCity] = useState('')
    const [facilities, setFacilities] = useState([])
    const [featuredFacilities, setFeaturedFacilities] = useState([])
    const [hasSearched, setHasSearched] = useState(false)
    const [loading, setLoading] = useState(false)
    const [featuredPage, setFeaturedPage] = useState(0)
    const [searchPage, setSearchPage] = useState(0)
    const [featuredPagination, setFeaturedPagination] = useState({})
    const [searchPagination, setSearchPagination] = useState({})

    const sportsName = [
        { label: 'Pádel', value: 'PADEL' },
        { label: 'Tenis', value: 'TENNIS' },
        { label: 'Futbol 7', value: 'FOOTBALL7' },
        { label: 'Futbol 11', value: 'FOOTBALL11' },
        { label: 'Futbol sala', value: 'FUTSAL' },
        { label: 'Baloncesto', value: 'BASKETBALL' },
        { label: 'Volleyball', value: 'VOLLEYBALL' },
        { label: 'Badminton', value: 'BADMINTON' },
        { label: 'Squash', value: 'SQUASH' },
        { label: 'Escalada', value: 'CLIMBING' },
        { label: 'Natación', value: 'SWIMINGPOOL' }
    ]

    useEffect(() => {

        async function getFacilities() {

            const params = new URLSearchParams({
                page: featuredPage
            })

            const url = `${API_URL}/search?${params.toString()}`

            try {
                const response = await fetch(url)

                if (!response.ok) {
                    throw new Error('Error al consultar las instalaciones')
                }

                const data = await response.json()

                setFeaturedFacilities(data.content)

                setFeaturedPagination({
                    totalPages: data.totalPages,
                    number: data.number,
                    first: data.first,
                    last: data.last
                })

            } catch (error) {
                alert('El servidor ha fallado')
            }
        }

        getFacilities()

    }, [featuredPage])


    async function loadSearchPage(page, selectedSport = sport) {

        const params = new URLSearchParams({
            city: city,
            sportType: selectedSport,
            page: page
        })

        const url = `${API_URL}/search?${params.toString()}`

        setLoading(true)

        try {
            const response = await fetch(url)

            if (!response.ok) {
                throw new Error('Error al consultar las instalaciones')
            }

            const data = await response.json()

            setFacilities(data.content)

            setSearchPagination({
                totalPages: data.totalPages,
                number: data.number,
                first: data.first,
                last: data.last
            })

            setSearchPage(page)
            setHasSearched(true)

        } catch (error) {
            alert('El servidor ha fallado')
        } finally {
            setLoading(false)
        }
    }


    async function searchFacility(event) {

        event.preventDefault()

        if (sport === '') {
            alert('Debes seleccionar un deporte')
            return
        }

        await loadSearchPage(0)
    }


    function searchBySport(sportValue) {
        setSport(sportValue)
        loadSearchPage(0, sportValue)
    }


    return (
        <div className="home">
            <Header />

            <main>

                <section className="hero-section">
                    <div className="hero-content">
                        <h1>
                            Encuentra el lugar perfecto
                            para practicar tu deporte favorito
                        </h1>

                        <p>
                            Descubre instalaciones deportivas cerca de ti
                            y reserva tu espacio de forma sencilla.
                        </p>

                        <a href="#featured-facilities" className="hero-button">
                            Explorar instalaciones
                        </a>
                    </div>
                </section>

                <section className="home-search"
                         id="search-facilities">
                    <div className="search-container">

                        <div className="search-heading">
                            <h2>Encuentra tu próxima instalación</h2>
                            <p>Busca por deporte y ubicación.</p>
                        </div>

                        <form className="search-form" onSubmit={searchFacility}>

                            <div className="search-field">
                                <label htmlFor="sport">Deporte</label>

                                <select
                                    id="sport"
                                    value={sport}
                                    onChange={event => setSport(event.target.value)}
                                >
                                    <option value="" disabled>
                                        Selecciona un deporte
                                    </option>

                                    {sportsName.map((sportName) => (
                                        <option
                                            key={sportName.value}
                                            value={sportName.value}
                                        >
                                            {sportName.label}
                                        </option>
                                    ))}
                                </select>
                            </div>

                            <div className="search-field">
                                <label htmlFor="location">Ubicación</label>

                                <input
                                    id="location"
                                    type="text"
                                    placeholder="Ciudad o población"
                                    value={city}
                                    onChange={event => setCity(event.target.value)}
                                />
                            </div>

                            <button
                                type="submit"
                                className="search-button"
                                disabled={loading}
                            >
                                {loading ? 'Buscando...' : 'Buscar'}
                            </button>

                        </form>
                    </div>
                </section>

                <section className="facilities-results">

                    {hasSearched && (
                        facilities.length === 0 ?

                            <p>No hay instalaciones deportivas</p>

                            :

                            <>
                                <h2>Instalaciones deportivas</h2>

                                <div className="facilities-grid">

                                    {facilities.map((facility) => (
                                        <FacilityCard
                                            key={facility.id}
                                            facility={facility}
                                        />
                                    ))}

                                </div>

                                <div className="pagination">

                                    <button
                                        onClick={() => loadSearchPage(searchPage - 1)}
                                        disabled={searchPagination.first || loading}
                                    >
                                        Anterior
                                    </button>

                                    <span>
                                        Página {searchPage + 1} de {searchPagination.totalPages}
                                    </span>

                                    <button
                                        onClick={() => loadSearchPage(searchPage + 1)}
                                        disabled={searchPagination.last || loading}
                                    >
                                        Siguiente
                                    </button>

                                </div>
                            </>
                    )}

                </section>

                {!hasSearched && (
                    <section className="sports-section">

                        <div className="section-heading">
                            <h2>Explora por deporte</h2>
                            <p>
                                Encuentra instalaciones para tu actividad favorita.
                            </p>
                        </div>

                        <div className="sports-grid">

                            {sportsName.map((sportName) => (
                                <button
                                    type="button"
                                    className="sport-card"
                                    key={sportName.value}
                                    onClick={() => searchBySport(sportName.value)}
                                >
                                    <span>{sportName.label}</span>
                                </button>
                            ))}

                        </div>
                    </section>
                )}

                <section className="facilities-section"
                         id="featured-facilities">

                    <div className="section-heading">
                        <h2>Instalaciones deportivas destacadas</h2>
                        <p>Descubre lugares donde disfrutar del deporte.</p>
                    </div>

                    <div className="facilities-grid">

                        {featuredFacilities.map((facility) => (
                            <FacilityCard
                                key={facility.id}
                                facility={facility}
                            />
                        ))}

                    </div>

                    <div className="pagination">

                        <button
                            onClick={() => setFeaturedPage(featuredPage - 1)}
                            disabled={featuredPagination.first}
                        >
                            Anterior
                        </button>

                        <span>
                            Página {featuredPage + 1} de {featuredPagination.totalPages}
                        </span>

                        <button
                            onClick={() => setFeaturedPage(featuredPage + 1)}
                            disabled={featuredPagination.last}
                        >
                            Siguiente
                        </button>

                    </div>

                </section>

            </main>

            <Footer nombre="SportSpot" />

        </div>
    )
}

export default Home

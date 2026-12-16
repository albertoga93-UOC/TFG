import './FacilityCard.css'
import { Link } from 'react-router-dom'

function FacilityCard({facility}){

    return(
        <Link to={`/facilities/${facility.id}`} className="facility-card">
             <div>
                 <img
                     className="facility-image"
                     src={facility.sportFacilityPhotos?.find(
                         photo => photo.sortOrder === 0
                     )?.url  || '/default-facility.jpg'}
                 />

                 <h3>{facility.name}</h3>

                 <div className="facility-info">
                     <div className="facility-rating">
                         <span className="rating-star">★</span>
                         <span className="rating-value">
                            {facility.averageAssessment != null
                            ? facility.averageAssessment.toFixed(1)
                              : '—'}
                            </span>
                         <span>
                     ({facility.numAssesment} Valoraciones)
                 </span>
                     </div>

                     <div className="facility-details">
                         <p>{facility.sportType}</p>
                         <p>-</p>
                         <p>{facility.city}</p>
                     </div>
                 </div>

                 <p className="facility-price">
                     {facility.pricePerHour} €
                     <span>/ hora</span>
                 </p>
             </div>
        </Link>)

} export default FacilityCard
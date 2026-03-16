import { useParams } from 'react-router-dom';

const TopsDetail = () => {
  const { id } = useParams();

  // In real projects, fetch data by id
  const product = {
    id: id,
    name: "ZIA TOP - GREEN EMBROIDERY",
    price: "3390.00",
    image: "/assets/zia-green.jpg",
    quantity: 10,
    reviews: [
      { user: "Anidda", comment: "Super comfy and pretty!", rating: 5 }
    ]
  };

  return (
    <div className="p-4">
      <img src={product.image} alt={product.name} className="w-96 rounded-lg shadow" />
      <h2 className="text-xl font-bold mt-4">{product.name}</h2>
      <p className="text-lg">LKR {product.price}</p>
      <p>Available: {product.quantity}</p>
      <button className="bg-black text-white py-2 px-4 rounded mt-2">Add to Cart</button>

      <div className="mt-6">
        <h3 className="text-lg font-semibold">Reviews</h3>
        {product.reviews.map((r, index) => (
          <div key={index}>
            <p><strong>{r.user}</strong>: {r.comment} ⭐{r.rating}</p>
          </div>
        ))}
      </div>
    </div>
  );
};

export default TopsDetail;

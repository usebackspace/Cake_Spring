// category carousel left write 
function scrollCarouselCake(direction) {
  const carousel = document.getElementById("cakeCarousel");
  const scrollAmount = 300; // adjust scroll distance
  carousel.scrollBy({
    left: direction * scrollAmount,
    behavior: 'smooth'
  });
}


function scrollCarousel(direction) {
  const carousel = document.getElementById("categoryCarousel");
  const scrollAmount = 300; // adjust scroll distance
  carousel.scrollBy({
    left: direction * scrollAmount,
    behavior: 'smooth'
  });
}


// change images on descritption page

function changeImage(img) {
  document.getElementById('mainImage').src = img.src;
}

const weightButtons = document.querySelectorAll('.weight-btn');
weightButtons.forEach(btn => {
  btn.addEventListener('click', () => {
    weightButtons.forEach(b => b.classList.remove('active'));
    btn.classList.add('active');
  });
});




const weightBtns = document.querySelectorAll(".weight-btn");
const price = document.getElementById("price-val");

let selectedWeight = "1 kg";
let selectedPrice = "1000";

// Handle weight + price update
weightBtns.forEach(btn => {
  btn.addEventListener("click", () => {

    // remove active from all
    weightBtns.forEach(w => w.classList.remove("active"));

    // highlight selected
    btn.classList.add("active");

    // update variables
    selectedWeight = btn.innerText.trim();
    selectedPrice = btn.dataset.price;

    // update UI
    price.textContent = selectedPrice;
  });
});

// BUY NOW → Redirect to AddToCart page
document.getElementById('buyNowBtn').addEventListener("click", () => {

  const productName = document.querySelector(".product-title").innerText;
  const productImage = document.getElementById("mainImage").src;

  const url = `/AddToCart?name=${encodeURIComponent(productName)}&weight=${encodeURIComponent(selectedWeight)}&price=${encodeURIComponent(selectedPrice)}&image=${encodeURIComponent(productImage)}`;

  window.location.href = url;
});




// customer ratings

const reviews = [
  {
    rating: "★★★★★",
    name: "Aarav Sharma",
    compliment: "Absolutely loved the freshness! CakyKrishna cakes always feel homemade and special."
  },
  {
    rating: "★★★★★",
    name: "Priya Verma",
    compliment: "Beautiful designs and delicious taste. Perfect for every celebration!"
  },
  {
    rating: "★★★★★",
    name: "Rohan Mehta",
    compliment: "Amazing customization! Got exactly what I imagined."
  },
  {
    rating: "★★★★★",
    name: "Sneha Kapoor",
    compliment: "Soft, tasty, and perfectly sweet. CakyKrishna never disappoints!"
  },
  {
    rating: "★★★★★",
    name: "Kunal Gupta",
    compliment: "Timely delivery and excellent detailing. Highly recommended!"
  },
  {
    rating: "★★★★★",
    name: "Ananya Joshi",
    compliment: "The cake looked stunning and tasted heavenly. Loved it!"
  },
  {
    rating: "★★★★★",
    name: "Vikram Singh",
    compliment: "One of the best homemade cakes I’ve ever had!"
  },
  {
    rating: "★★★★★",
    name: "Meera Iyer",
    compliment: "Perfect texture and flavor. You made our day special!"
  }
];




// // cardSlider
// document.addEventListener("DOMContentLoaded", function () {
//   document.querySelectorAll(".cake-slider").forEach(slider => {

//     const cakeList = slider.querySelector(".cake-list");
//     const nextBtn = slider.querySelector(".next-btn");
//     const prevBtn = slider.querySelector(".prev-btn");

//     if (!cakeList || !nextBtn || !prevBtn) return;

//     nextBtn.addEventListener("click", () => {
//       cakeList.scrollLeft += 350;
//     });

//     prevBtn.addEventListener("click", () => {
//       cakeList.scrollLeft -= 350;
//     });

//   });
// });



// Seacrh Bar





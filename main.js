/* ==========================================================================
   CLIMENTOS — Core interactions (nav, mega menu, forms, UI widgets)
   ========================================================================== */
(function(){
  "use strict";

  document.addEventListener("DOMContentLoaded", function(){

    /* ---------- Preloader ---------- */
    var loader = document.getElementById("loader");
    if(loader){
      window.addEventListener("load", function(){
        setTimeout(function(){ loader.classList.add("hide"); }, 400);
      });
      // Fallback in case 'load' already fired
      setTimeout(function(){ loader.classList.add("hide"); }, 2500);
    }

    /* ---------- Scroll progress bar ---------- */
    var progress = document.getElementById("scroll-progress");
    function updateProgress(){
      if(!progress) return;
      var h = document.documentElement;
      var scrolled = (h.scrollTop) / (h.scrollHeight - h.clientHeight) * 100;
      progress.style.width = (isFinite(scrolled) ? scrolled : 0) + "%";
    }
    document.addEventListener("scroll", updateProgress, {passive:true});
    updateProgress();

    /* ---------- Sticky header on scroll ---------- */
    var header = document.getElementById("site-header");
    function toggleHeader(){
      if(!header) return;
      if(window.scrollY > 40){ header.classList.add("scrolled"); }
      else{ header.classList.remove("scrolled"); }
    }
    document.addEventListener("scroll", toggleHeader, {passive:true});
    toggleHeader();

    /* ---------- Back to top ---------- */
    var backToTop = document.getElementById("back-to-top");
    function toggleBackToTop(){
      if(!backToTop) return;
      backToTop.classList.toggle("show", window.scrollY > 500);
    }
    document.addEventListener("scroll", toggleBackToTop, {passive:true});
    if(backToTop){
      backToTop.addEventListener("click", function(){
        window.scrollTo({top:0, behavior:"smooth"});
      });
    }

    /* ---------- Floating CTA ---------- */
    var floatCta = document.getElementById("floating-cta");
    if(floatCta){
      setTimeout(function(){
        function toggleFloat(){ floatCta.classList.toggle("show", window.scrollY > 700); }
        document.addEventListener("scroll", toggleFloat, {passive:true});
        toggleFloat();
      }, 300);
    }

    /* ---------- Mobile nav ---------- */
    var navToggle = document.querySelector(".nav-toggle");
    var mobileNav = document.querySelector(".mobile-nav");
    var backdrop = document.querySelector(".nav-backdrop");
    var mobileClose = document.querySelector(".mobile-close");

    function openMobile(){
      if(mobileNav) mobileNav.classList.add("open");
      if(backdrop) backdrop.classList.add("show");
      document.body.style.overflow = "hidden";
    }
    function closeMobile(){
      if(mobileNav) mobileNav.classList.remove("open");
      if(backdrop) backdrop.classList.remove("show");
      document.body.style.overflow = "";
    }
    if(navToggle) navToggle.addEventListener("click", openMobile);
    if(mobileClose) mobileClose.addEventListener("click", closeMobile);
    if(backdrop) backdrop.addEventListener("click", closeMobile);

    document.querySelectorAll(".mobile-nav li.has-children > a").forEach(function(a){
      a.addEventListener("click", function(e){
        e.preventDefault();
        a.parentElement.classList.toggle("open");
      });
    });

    /* ---------- Button ripple ---------- */
    document.querySelectorAll(".btn").forEach(function(btn){
      btn.addEventListener("click", function(e){
        var rect = btn.getBoundingClientRect();
        var ripple = document.createElement("span");
        ripple.className = "ripple";
        var size = Math.max(rect.width, rect.height);
        ripple.style.width = ripple.style.height = size + "px";
        ripple.style.left = (e.clientX - rect.left - size/2) + "px";
        ripple.style.top = (e.clientY - rect.top - size/2) + "px";
        btn.appendChild(ripple);
        setTimeout(function(){ ripple.remove(); }, 650);
      });
    });

    /* ---------- FAQ accordion ---------- */
    document.querySelectorAll(".faq-item").forEach(function(item){
      var q = item.querySelector(".faq-q");
      var a = item.querySelector(".faq-a");
      if(!q || !a) return;
      q.addEventListener("click", function(){
        var isOpen = item.classList.contains("open");
        item.closest(".faq-list").querySelectorAll(".faq-item").forEach(function(other){
          other.classList.remove("open");
          other.querySelector(".faq-a").style.maxHeight = null;
        });
        if(!isOpen){
          item.classList.add("open");
          a.style.maxHeight = a.scrollHeight + "px";
        }
      });
    });

    /* ---------- Testimonial slider ---------- */
    var testiSlides = document.querySelector(".testi-slides");
    if(testiSlides){
      var slides = testiSlides.children;
      var total = slides.length;
      var idx = 0;
      var dots = document.querySelectorAll(".testi-dots span");
      function go(i){
        idx = (i + total) % total;
        testiSlides.style.transform = "translateX(-" + (idx*100) + "%)";
        dots.forEach(function(d,di){ d.classList.toggle("active", di===idx); });
      }
      document.querySelectorAll(".testi-nav .next").forEach(function(b){ b.addEventListener("click", function(){ go(idx+1); }); });
      document.querySelectorAll(".testi-nav .prev").forEach(function(b){ b.addEventListener("click", function(){ go(idx-1); }); });
      dots.forEach(function(d,di){ d.addEventListener("click", function(){ go(di); }); });
      go(0);
      setInterval(function(){ go(idx+1); }, 6000);
    }

    /* ---------- Filter tabs (portfolio / tech) ---------- */
    document.querySelectorAll("[data-filter-group]").forEach(function(group){
      var buttons = group.querySelectorAll("[data-filter]");
      var targetSel = group.getAttribute("data-filter-group");
      var items = document.querySelectorAll(targetSel + " [data-cat]");
      buttons.forEach(function(btn){
        btn.addEventListener("click", function(){
          buttons.forEach(function(b){ b.classList.remove("active"); });
          btn.classList.add("active");
          var f = btn.getAttribute("data-filter");
          items.forEach(function(it){
            var show = f === "all" || it.getAttribute("data-cat") === f;
            it.style.display = show ? "" : "none";
          });
        });
      });
    });
// ======================================
// SERVICES PINNED SLIDER
// ======================================
if(typeof gsap!=="undefined"){

gsap.registerPlugin(ScrollTrigger);

gsap.utils.toArray(".service-card").forEach((card,i)=>{

gsap.from(card,{

opacity:0,

y:100,

duration:1,

ease:"power3.out",

scrollTrigger:{

trigger:card,

start:"top 80%",

toggleActions:"play none none reverse"

}

});

});

ScrollTrigger.create({

trigger:".sticky-services",

start:"top 100",

end:"bottom bottom",

pin:true,

pinSpacing:true

});

}
   

    /* ---------- Current year ---------- */
    document.querySelectorAll(".cur-year").forEach(function(el){
      el.textContent = new Date().getFullYear();
    });

  });
})();
const form = document.getElementById("contactForm");

if (form) {

    form.addEventListener("submit", async function (e) {

        e.preventDefault();

        const data = {
            fullName: form.fullName.value,
            email: form.email.value,
            phone: form.phone.value,
            companyName: form.companyName.value,
            country: form.country.value,
             budget: form.budget.value,
            serviceRequired: form.serviceRequired.value,
            subject: form.subject.value,
            message: form.message.value
        };

        try {

            const response = await fetch(
                "http://localhost:8080/api/v1/leads",
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(data)
                }
            );

            const result = await response.json();

            if (response.ok) {

                alert(
                    "Thank you!\n\nReference No: "
                    + result.data.referenceNo
                );

                form.reset();

            } else {

                alert(result.message);

                console.log(result);

            }

        } catch (error) {

            console.error(error);

            alert("Unable to contact server.");

        }

    });

}
const links = document.querySelectorAll(".service-progress a");

const observer = new IntersectionObserver((entries)=>{

    entries.forEach(entry=>{

        if(entry.isIntersecting){

            links.forEach(link=>link.classList.remove("is-active"));

            const active = document.querySelector(
                '.service-progress a[href="#'+entry.target.id+'"]'
            );

            if(active){
                active.classList.add("is-active");
            }

        }

    });

},{
    rootMargin:"-30% 0px -60% 0px"
});

document.querySelectorAll(".service-card").forEach(card=>{
    observer.observe(card);
});

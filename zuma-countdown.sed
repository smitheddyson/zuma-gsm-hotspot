/<body>/a\
<div id="ad-gate" style="position:fixed;inset:0;z-index:9999;background:#080e19;display:flex;align-items:center;justify-content:center;padding:20px;text-align:center;">\
<div style="max-width:420px;background:#172437;border:2px solid #eab308;border-radius:18px;padding:30px;width:100%;">\
<div style="font-size:34px;font-weight:900;color:#fbbf24;">ZUMA GSM</div>\
<h2 style="color:white;">Welcome to ZUMA GSM</h2>\
<p style="color:#e2e8f0;">Please wait 15 seconds before continuing.</p>\
<div id="countdown" style="font-size:58px;font-weight:bold;color:#fbbf24;margin:20px;">15</div>\
<p id="wait-message" style="color:#e2e8f0;">Your page will continue in 15 seconds.</p>\
<button id="continue-button" disabled style="width:100%;padding:15px;border:0;border-radius:9px;background:#64748b;color:white;font-size:17px;font-weight:bold;">Please wait...</button>\
</div>\
</div>\
<script>\
(function(){\
var seconds=15;\
var counter=document.getElementById('countdown');\
var message=document.getElementById('wait-message');\
var button=document.getElementById('continue-button');\
var timer=setInterval(function(){\
seconds--;\
counter.textContent=seconds;\
message.textContent=seconds>0?'Your page will continue in '+seconds+' seconds.':'You can now continue.';\
if(seconds<=0){\
clearInterval(timer);\
button.disabled=false;\
button.textContent='CONTINUE TO ZUMA GSM';\
button.style.background='#eab308';\
button.style.color='#111827';\
}\
},1000);\
button.addEventListener('click',function(){\
if(!button.disabled){document.getElementById('ad-gate').remove();}\
});\
})();\
</script>

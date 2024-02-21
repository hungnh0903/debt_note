/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

    const formOpenBtn = document.querySelector("#form-open"),
            home = document.querySelector(".home"),
            formContainer = document.querySelector(".form_container"),
            formCloseBtn = document.querySelector(".form_close");

    formOpenBtn.addEventListener("click", () => home.classList.add("show"));
    formCloseBtn.addEventListener("click", () => home.classList.remove("show"));
    

    document.addEventListener('DOMContentLoaded', function () {
        var form = document.querySelector('form');

        form.addEventListener('submit', function (event) {
            var messType = document.querySelector('input[name="messType"]').value;
            var messContent = document.querySelector('input[name="messContent"]').value;
            var userName = document.querySelector('input[name="userName"]').value;

            if (!messType || !messContent || !userName) {
                event.preventDefault(); // Ngăn chặn việc submit form nếu có trường nào đó rỗng
                alert('Vui lòng điền đầy đủ thông tin');
            }
        });
    });


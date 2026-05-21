package com.example.fitness;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test-api")
    public String testApiPage() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Тест аутентификации</title>
                <style>
                    body { font-family: Arial; margin: 40px; }
                    form { max-width: 400px; margin: 20px 0; padding: 20px; border: 1px solid #ccc; }
                    input, button { width: 100%; padding: 10px; margin: 5px 0; }
                    .result { background: #f5f5f5; padding: 15px; margin-top: 20px; }
                </style>
            </head>
            <body>
                <h2>🔐 Тест регистрации и входа</h2>
                
                <form id="registerForm">
                    <h3>📝 Регистрация</h3>
                    <input type="text" name="username" placeholder="Имя пользователя" value="testuser">
                    <input type="email" name="email" placeholder="Email" value="test@example.com">
                    <input type="password" name="password" placeholder="Пароль" value="123456">
                    <button type="submit">Зарегистрироваться</button>
                </form>
                
                <form id="loginForm">
                    <h3>🔑 Вход</h3>
                    <input type="email" name="email" placeholder="Email" value="test@example.com">
                    <input type="password" name="password" placeholder="Пароль" value="123456">
                    <button type="submit">Войти</button>
                </form>
                
				<form id="changePasswordForm" style="display: none;">
				    <h3> Смена пароля</h3>
				    <input type="password" name="currentPassword" placeholder="Текущий пароль" value="123456">
				    <input type="password" name="newPassword" placeholder="Новый пароль" value="newpassword123">
				    <button type="submit">Сменить пароль</button>
				</form>
				
				
                
                <div>
                    <h3>📊 Проверка</h3>
                    <button onclick="checkAuth()">Проверить аутентификацию</button>
                    <button onclick="getProfile()">Получить профиль</button>
                    <button onclick="logout()">Выйти</button>
                    <button onclick="initExercises()">Инициализировать упражнения в БД</button>
                    <button onclick="showPasswordForm()">Сменить пароль</button>
                </div>
                
                <div id="result" class="result"></div>

           <script>
                    function displayResult(data) {
                        document.getElementById('result').innerHTML = 
                            '<pre>' + JSON.stringify(data, null, 2) + '</pre>';
                    }
                    
                    // Регистрация
                    document.getElementById('registerForm').addEventListener('submit', async function(e) {
                        e.preventDefault();
                        const formData = new FormData(this);
                        const data = {
                            username: formData.get('username'),
                            email: formData.get('email'),
                            password: formData.get('password')
                        };
                        
                        try {
                            const response = await fetch('/api/auth/register', {
                                method: 'POST',
                                headers: { 'Content-Type': 'application/json' },
                                body: JSON.stringify(data),
                                credentials: 'include'
                            });
                            const result = await response.json();
                            displayResult(result);
                        } catch (error) {
                            displayResult({error: error.message});
                        }
                    });
                    
                    // Вход
                    document.getElementById('loginForm').addEventListener('submit', async function(e) {
                        e.preventDefault();
                        const formData = new FormData(this);
		        		const data = {
		                email: formData.get('email'),
		                password: formData.get('password')
		            };
		            
		            try {
		                const response = await fetch('/api/auth/login', {
		                    method: 'POST',
		                    headers: { 'Content-Type': 'application/json' },
		                    body: JSON.stringify(data),
		                    credentials: 'include'
		                });
		                const result = await response.json();
		                displayResult(result);
		            } catch (error) {
		                displayResult({error: error.message});
		            }
		        });
		        
		        // Проверка аутентификации
		        async function checkAuth() {
		            try {
		                const response = await fetch('/api/auth/check', {
		                    credentials: 'include'
		                });
		                const result = await response.json();
		                displayResult(result);
		            } catch (error) {
		                displayResult({error: error.message});
		            }
		        }
		        
		        // Получение профиля
		        async function getProfile() {
		            try {
		                const response = await fetch('/api/user/profile', {
		                    credentials: 'include'
		                });
		                const result = await response.json();
		                displayResult(result);
		            } catch (error) {
		                displayResult({error: error.message});
		            }
		        }
		        
		        // Выход
		        async function logout() {
		            try {
		                const response = await fetch('/api/auth/logout', {
		                    method: 'POST',
		                    credentials: 'include'
		                });
		                const result = await response.json();
		                displayResult(result);
		            } catch (error) {
		                displayResult({error: error.message});
		            }
		        }
		
			
			    async function initExercises() {
		        		try {
		        		    const response = await fetch('/api/exercises/init', {
		        		        method: 'POST',
		        		        credentials: 'include'
		        		    });
		        		    const result = await response.text();
		        		    displayResult({message: result});
		        		} catch (error) {
		        			displayResult({error: error.message});
		        		}
			    }
			    
			    // Показать/скрыть форму смены пароля
				function showPasswordForm() {
				    const form = document.getElementById('changePasswordForm');
				    form.style.display = form.style.display === 'none' ? 'block' : 'none';
				}
				
				// Смена пароля
				document.getElementById('changePasswordForm').addEventListener('submit', async function(e) {
				    e.preventDefault();
				    const formData = new FormData(this);
				    const data = {
				        currentPassword: formData.get('currentPassword'),
				        newPassword: formData.get('newPassword')
				    };
				    
				    try {
				        const response = await fetch('/api/auth/change-password', {
				            method: 'POST',
				            headers: { 'Content-Type': 'application/json' },
				            body: JSON.stringify(data),
				            credentials: 'include'
				        });
				        const result = await response.json();
				        displayResult(result);
				    } catch (error) {
				        displayResult({error: error.message});
				    }
				});
			    
			    // Тест плохой регистрации (должны вернуться ошибки валидации)
				async function testBadRegistration() {
				    const badData = {
				        username: "ab",        // слишком короткое
				        email: "invalid-email", // некорректный email
				        password: "123"        // слишком короткий
				    };
				    
				    try {
				        const response = await fetch('/api/auth/register', {
				            method: 'POST',
				            headers: { 'Content-Type': 'application/json' },
				            body: JSON.stringify(badData)
				        });
				        const result = await response.json();
				        displayResult(result);
				    } catch (error) {
				        displayResult({error: error.message});
				    }
				}
				
				// Тест хорошей регистрации
				async function testGoodRegistration() {
				    const goodData = {
				        username: "validuser" + Math.floor(Math.random() * 1000), // уникальное имя
				        email: "valid" + Math.floor(Math.random() * 1000) + "@example.com",
				        password: "123456"
				    };
				    
				    try {
				        const response = await fetch('/api/auth/register', {
				            method: 'POST',
				            headers: { 'Content-Type': 'application/json' },
				            body: JSON.stringify(goodData)
				        });
				        const result = await response.json();
				        displayResult(result);
				    } catch (error) {
				        displayResult({error: error.message});
				    }
				}
			    
		    </script>
		</body>
</html>
""";
}

@GetMapping("/ping")
public String ping() {
return "Сервер работает";
}

@GetMapping("/test/simple")
public String testSimple() {
return "✅ Простой тест работает";
}
}
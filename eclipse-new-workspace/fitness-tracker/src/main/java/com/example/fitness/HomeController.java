package com.example.fitness;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html lang='ru'>");
        html.append("<head>");
        html.append("<meta charset='UTF-8'>");
        html.append("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        html.append("<title>Фитнес-Трекер</title>");
        html.append("<style>");
        html.append("body { font-family: Arial, sans-serif; margin: 40px; line-height: 1.6; }");
        html.append("h1 { color: #2c3e50; }");
        html.append("h2 { color: #34495e; }");
        html.append("h3 { color: #7f8c8d; margin-top: 20px; }");
        html.append("ul { list-style-type: none; padding: 0; }");
        html.append("li { margin: 8px 0; }");
        html.append("a { color: #3498db; text-decoration: none; padding: 5px 10px; border: 1px solid #3498db; border-radius: 4px; display: inline-block; }");
        html.append("a:hover { background-color: #3498db; color: white; }");
        html.append(".container { max-width: 800px; margin: 0 auto; }");
        html.append(".section { margin-bottom: 30px; padding: 20px; background: #f8f9fa; border-radius: 8px; }");
        html.append("</style>");
        html.append("</head>");
        html.append("<body>");
        html.append("<div class='container'>");
        
        // Заголовок
        html.append("<h1>Фитнес-Трекер</h1>");
        
        // Быстрые ссылки
        html.append("<div class='section'>");
        html.append("<h2>Основные разделы</h2>");
        html.append("<ul>");
        html.append("<li><a href='/api/exercises/'>Все упражнения</a></li>");
        html.append("<li><a href='/api/exercises/muscle-groups'>Все группы мышц</a></li>");
        html.append("<li><a href='/api/exercises/exercise-types'> Все типы упражнений</a></li>");
        html.append("</ul>");
        html.append("</div>");
        
        // Фильтрация по группам мышц
        html.append("<div class='section'>");
        html.append("<h2> Фильтрация по группам мышц</h2>");
        html.append("<ul>");
        html.append("<li><a href='/api/exercises/muscle/CHEST'>Грудь</a></li>");
        html.append("<li><a href='/api/exercises/muscle/BACK'>Спина</a></li>");
        html.append("<li><a href='/api/exercises/muscle/BICEPS'>Бицепс</a></li>");
        html.append("<li><a href='/api/exercises/muscle/TRICEPS'>Трицепс</a></li>");
        html.append("<li><a href='/api/exercises/muscle/SHOULDERS'>Плечи</a></li>");
        html.append("<li><a href='/api/exercises/muscle/QUADRICEPS'>Квадрицепс</a></li>");
        html.append("<li><a href='/api/exercises/muscle/HAMSTRINGS'>Бицепс бедра</a></li>");
        html.append("<li><a href='/api/exercises/muscle/GLUTES'>Ягодицы</a></li>");
        html.append("<li><a href='/api/exercises/muscle/CALVES'>Икры</a></li>");
        html.append("<li><a href='/api/exercises/muscle/PRESS'>Пресс</a></li>");
        html.append("</ul>");
        html.append("</div>");
        
        // Фильтрация по типу упражнений
        html.append("<div class='section'>");
        html.append("<h2> Фильтрация по типу упражнений</h2>");
        html.append("<ul>");
        html.append("<li><a href='/api/exercises/type/REPS'> Силовые (повторения)</a></li>");
        html.append("<li><a href='/api/exercises/type/TIME'> На время</a></li>");
        html.append("<li><a href='/api/exercises/type/DISTANCE'> На дистанцию</a></li>");
        html.append("</ul>");
        html.append("</div>");
        
        // Комбинированный поиск
        html.append("<div class='section'>");
        html.append("<h2> Комбинированный поиск</h2>");
        html.append("<ul>");
        html.append("<li><a href='/api/exercises/search?muscleGroup=CHEST&maxDifficulty=3'>Грудь + сложность ≤ 3</a></li>");
        html.append("<li><a href='/api/exercises/search?exerciseType=REPS&muscleGroup=BICEPS'>Силовые на бицепс</a></li>");
        html.append("<li><a href='/api/exercises/search?muscleGroup=QUADRICEPS&exerciseType=REPS'>Силовые на квадрицепс</a></li>");
        html.append("<li><a href='/api/exercises/search/name?name=жим'> Поиск: 'жим'</a></li>");
        html.append("<li><a href='/api/exercises/search/name?name=бег'> Поиск: 'бег'</a></li>");
        html.append("</ul>");
        html.append("</div>");
        
        // Информация о проекте
        html.append("<div class='section'>");
        html.append("<h2> О проекте</h2>");
        html.append("<p><strong>Текущий функционал:</strong></p>");
        html.append("<ul>");
        html.append("<li> Каталог упражнений с детальными группами мышц</li>");
        html.append("<li> Фильтрация по группам мышц и типу упражнений</li>");
        html.append("<li> Поиск по названию</li>");
        html.append("<li> Комбинированная фильтрация</li>");
        html.append("</ul>");
        html.append("<p><strong>Следующие шаги:</strong> создание тренировок, календарь, профиль пользователя</p>");
        html.append("</div>");
        
        html.append("</div>");
        html.append("</body>");
        html.append("</html>");
        
        return html.toString();
    }
    
    @GetMapping("/auth")
    public String authDemo() {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html lang='ru'>");
        html.append("<head><meta charset='UTF-8'><title>Демо аутентификации</title>");
        html.append("<style>");
        html.append("body { font-family: Arial; margin: 40px; }");
        html.append(".container { max-width: 600px; margin: 0 auto; }");
        html.append(".form-group { margin: 15px 0; }");
        html.append("label { display: block; margin-bottom: 5px; }");
        html.append("input { width: 100%; padding: 8px; margin: 5px 0; }");
        html.append("button { background: #3498db; color: white; padding: 10px 20px; border: none; cursor: pointer; }");
        html.append("button:hover { background: #2980b9; }");
        html.append("</style>");
        html.append("</head>");
        html.append("<body>");
        html.append("<div class='container'>");
        
        html.append("<h1>🔐 Демонстрация аутентификации</h1>");
        
        // Форма регистрации
        html.append("<div style='border: 1px solid #ccc; padding: 20px; margin: 20px 0;'>");
        html.append("<h2>📝 Регистрация</h2>");
        html.append("<form id='registerForm'>");
        html.append("<div class='form-group'>");
        html.append("<label>Имя пользователя:</label>");
        html.append("<input type='text' name='username' required>");
        html.append("</div>");
        html.append("<div class='form-group'>");
        html.append("<label>Email:</label>");
        html.append("<input type='email' name='email' required>");
        html.append("</div>");
        html.append("<div class='form-group'>");
        html.append("<label>Пароль:</label>");
        html.append("<input type='password' name='password' required>");
        html.append("</div>");
        html.append("<button type='submit'>Зарегистрироваться</button>");
        html.append("</form>");
        html.append("</div>");
        
        // Форма входа
        html.append("<div style='border: 1px solid #ccc; padding: 20px; margin: 20px 0;'>");
        html.append("<h2>🔑 Вход</h2>");
        html.append("<form id='loginForm'>");
        html.append("<div class='form-group'>");
        html.append("<label>Email:</label>");
        html.append("<input type='email' name='email' required>");
        html.append("</div>");
        html.append("<div class='form-group'>");
        html.append("<label>Пароль:</label>");
        html.append("<input type='password' name='password' required>");
        html.append("</div>");
        html.append("<button type='submit'>Войти</button>");
        html.append("</form>");
        html.append("</div>");
        
        // Информация о API
        html.append("<div style='background: #f8f9fa; padding: 15px; border-radius: 5px;'>");
        html.append("<h3>📚 Доступные API endpoints:</h3>");
        html.append("<ul>");
        html.append("<li><strong>POST /api/auth/register</strong> - Регистрация</li>");
        html.append("<li><strong>POST /api/auth/login</strong> - Вход</li>");
        html.append("<li><strong>POST /api/auth/logout</strong> - Выход</li>");
        html.append("<li><strong>GET /api/auth/me</strong> - Текущий пользователь</li>");
        html.append("<li><strong>GET /api/user/profile</strong> - Профиль</li>");
        html.append("<li><strong>PUT /api/user/profile</strong> - Обновление профиля</li>");
        html.append("<li><strong>PUT /api/user/password</strong> - Смена пароля</li>");
        html.append("</ul>");
        html.append("</div>");
        
        html.append("</div>");
        
        // Простой JavaScript для демонстрации
        html.append("<script>");
        html.append("document.getElementById('registerForm').addEventListener('submit', function(e) {");
        html.append("e.preventDefault();");
        html.append("const formData = new FormData(this);");
        html.append("const data = {");
        html.append("username: formData.get('username'),");
        html.append("email: formData.get('email'),");
        html.append("password: formData.get('password')");
        html.append("};");
        html.append("alert('Регистрация: ' + JSON.stringify(data));");
        html.append("});");
        html.append("</script>");
        
        html.append("</body>");
        html.append("</html>");
        
        return html.toString();
    }
}
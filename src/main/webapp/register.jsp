<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <!DOCTYPE html>
  <html lang="en">

  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta name="description"
      content="Create your GameJab account to join the gaming community, write reviews, and participate in forums." />
    <title>GameJab • Register</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
      rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/styles.css" />
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" />
    <script>window.__ctx = "${pageContext.request.contextPath}";</script>
  </head>

  <body>
    <jsp:include page="/WEB-INF/includes/topbar.jspf" />

    <main class="container">
      <div class="auth-container">
        <div class="panel">
          <div class="pad">
            <!-- Header -->
            <div style="text-align: center; margin-bottom: var(--space-lg);">
              <div style="font-size: 2.5rem; color: var(--accent); margin-bottom: var(--space-sm);">
                <i class="fa-solid fa-user-plus"></i>
              </div>
              <h1 style="margin: 0; font-size: var(--font-size-2xl);">Join GameJab</h1>
              <p style="margin: var(--space-xs) 0 0; color: var(--text-muted);">Create your account in seconds</p>
            </div>

            <!-- Messages -->
            <% String err=(String) request.getAttribute("error"); %>
              <% if (err !=null) { %>
                <div class="msg bad mb-md">
                  <i class="fa-solid fa-circle-exclamation"></i>
                  <%= err %>
                </div>
                <% } %>

                  <!-- Form -->
                  <form class="form" method="post" action="${pageContext.request.contextPath}/register"
                    id="register-form">
                    <div>
                      <label for="username">Username</label>
                      <input id="username" name="username" required maxlength="50"
                        placeholder="Choose a unique username" autocomplete="username" />
                    </div>
                    <div>
                      <label for="email">Email</label>
                      <input id="email" name="email" required type="email" maxlength="255" placeholder="your@email.com"
                        autocomplete="email" />
                    </div>
                    <div>
                      <label for="password">Password</label>
                      <input id="password" name="password" required type="password" maxlength="255"
                        placeholder="Create a password" autocomplete="new-password" />
                      <div class="help">
                        <i class="fa-solid fa-info-circle"></i>
                        School MVP: passwords stored in plain text (for demo purposes only).
                      </div>
                    </div>
                    <button class="btn primary" type="submit" style="width: 100%; margin-top: var(--space-sm);">
                      <i class="fa-solid fa-rocket"></i> Create Account
                    </button>
                  </form>

                  <div class="hr"></div>

                  <!-- Login Link -->
                  <div style="text-align: center;">
                    <p class="mini" style="margin: 0 0 var(--space-sm);">Already have an account?</p>
                    <a class="btn" href="${pageContext.request.contextPath}/login" style="width: 100%;">
                      <i class="fa-solid fa-right-to-bracket"></i> Sign In
                    </a>
                  </div>
          </div>
        </div>
      </div>
    </main>

    <jsp:include page="/WEB-INF/includes/chat.jspf" />
    <jsp:include page="/WEB-INF/includes/footer.jspf" />
    <script src="${pageContext.request.contextPath}/assets/app.js"></script>
  </body>

  </html>

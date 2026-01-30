<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <!DOCTYPE html>
  <html lang="en">

  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta name="description" content="Login to GameJab to access reviews, forums, and your gaming community." />
    <title>GameJab • Login</title>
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
                <i class="fa-solid fa-gamepad"></i>
              </div>
              <h1 style="margin: 0; font-size: var(--font-size-2xl);">Welcome back</h1>
              <p style="margin: var(--space-xs) 0 0; color: var(--text-muted);">Sign in to continue to GameJab</p>
            </div>

            <!-- Messages -->
            <% String err=(String) request.getAttribute("error"); %>
              <% if (err !=null) { %>
                <div class="msg bad mb-md">
                  <i class="fa-solid fa-circle-exclamation"></i>
                  <%= err %>
                </div>
                <% } %>
                  <% String ok=request.getParameter("msg"); %>
                    <% if (ok !=null && !ok.trim().isEmpty()) { %>
                      <div class="msg ok mb-md">
                        <i class="fa-solid fa-circle-check"></i>
                        <%= ok %>
                      </div>
                      <% } %>

                        <!-- Form -->
                        <form class="form" method="post" action="${pageContext.request.contextPath}/login"
                          id="login-form">
                          <div>
                            <label for="identifier">Username or Email</label>
                            <input id="identifier" name="identifier" required maxlength="255"
                              placeholder="Enter your username or email" autocomplete="username" />
                          </div>
                          <div>
                            <label for="password">Password</label>
                            <input id="password" name="password" required type="password" maxlength="255"
                              placeholder="Enter your password" autocomplete="current-password" />
                          </div>
                          <button class="btn primary" type="submit" style="width: 100%; margin-top: var(--space-sm);">
                            <i class="fa-solid fa-right-to-bracket"></i> Login
                          </button>
                        </form>

                        <div class="hr"></div>

                        <!-- Register Link -->
                        <div style="text-align: center;">
                          <p class="mini" style="margin: 0 0 var(--space-sm);">Don't have an account?</p>
                          <a class="btn" href="${pageContext.request.contextPath}/register" style="width: 100%;">
                            <i class="fa-solid fa-user-plus"></i> Create Account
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

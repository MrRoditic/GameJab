<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <!DOCTYPE html>
  <html lang="en">

  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta name="description" content="Write or edit your review for ${game.name} on GameJab." />
    <title>GameJab • Review</title>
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
      <div class="auth-container" style="max-width: 560px;">
        <div class="panel">
          <div class="pad">
            <!-- Header -->
            <div class="row">
              <div>
                <h1 style="margin: 0; font-size: var(--font-size-2xl);">
                  <i class="fa-solid fa-pen-to-square" style="color: var(--accent);"></i> ${mode}
                </h1>
                <div class="mini mt-sm">
                  <i class="fa-solid fa-gamepad"></i> Game: <strong style="color: var(--text);">${game.name}</strong>
                </div>
              </div>
              <a class="btn" href="${pageContext.request.contextPath}/game?id=${game.id}">
                <i class="fa-solid fa-arrow-left"></i> Back
              </a>
            </div>

            <div class="hr"></div>

            <!-- Messages -->
            <% String err=(String) request.getAttribute("error"); %>
              <% if (err !=null) { %>
                <div class="msg bad mb-md">
                  <i class="fa-solid fa-circle-exclamation"></i>
                  <%= err %>
                </div>
                <% } %>

                  <!-- Form -->
                  <form class="form" method="post" action="${pageContext.request.contextPath}/review" id="review-form">
                    <input type="hidden" name="gameId" value="${game.id}" />

                    <div>
                      <label for="rating">Your Rating</label>
                      <div
                        style="display: flex; gap: var(--space-sm); align-items: center; margin-bottom: var(--space-sm);">
                        <select id="rating" name="rating" required style="max-width: 120px;">
                          <% Integer rating=(Integer) request.getAttribute("rating"); int current=rating==null ? 5 :
                            rating.intValue(); for (int i=1; i <=5; i++) { String sel=(i==current) ? "selected" : "" ;
                            %>
                            <option value="<%= i %>" <%=sel %>><%= i %> Star<%= i> 1 ? "s" : "" %></option>
                            <% } %>
                        </select>
                        <div class="star-rating" style="font-size: 1.25rem;">
                          <i class="fa-solid fa-star"></i>
                          <i class="fa-solid fa-star"></i>
                          <i class="fa-solid fa-star"></i>
                          <i class="fa-solid fa-star"></i>
                          <i class="fa-solid fa-star"></i>
                        </div>
                      </div>
                    </div>

                    <div>
                      <label for="reviewText">Your Review</label>
                      <textarea id="reviewText" name="reviewText" maxlength="1200" required
                        placeholder="Share your thoughts about this game. What did you love? What could be better?"
                        style="min-height: 180px;">${reviewText}</textarea>
                      <div class="help">
                        <i class="fa-solid fa-info-circle"></i>
                        You can edit your review anytime. No delete option in MVP.
                      </div>
                    </div>

                    <button class="btn primary" type="submit" style="width: 100%;">
                      <i class="fa-solid fa-floppy-disk"></i> Save Review
                    </button>
                  </form>
          </div>
        </div>
      </div>
    </main>

    <jsp:include page="/WEB-INF/includes/chat.jspf" />
    <jsp:include page="/WEB-INF/includes/footer.jspf" />
    <script src="${pageContext.request.contextPath}/assets/app.js"></script>
  </body>

  </html>

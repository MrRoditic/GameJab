<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
      <meta charset="UTF-8" />
      <meta name="viewport" content="width=device-width, initial-scale=1.0" />
      <meta name="description" content="Your GameJab profile - view your stats, reviews, and activity." />
      <title>GameJab • Profile</title>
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
        <div class="split" style="margin-top: var(--space-xl);">
          <!-- Profile Info -->
          <section class="panel">
            <div class="pad">
              <h1 style="margin: 0 0 var(--space-lg); font-size: var(--font-size-2xl);">
                <i class="fa-solid fa-user-circle" style="color: var(--accent);"></i> Profile
              </h1>

              <!-- User Card -->
              <div class="msg" style="padding: var(--space-lg);">
                <div style="display: flex; align-items: center; gap: var(--space-md);">
                  <div
                    style="width: 60px; height: 60px; border-radius: var(--radius-full); background: var(--accent-dim); display: flex; align-items: center; justify-content: center; font-size: 1.5rem; color: var(--accent); border: 2px solid var(--accent);">
                    <i class="fa-solid fa-user"></i>
                  </div>
                  <div>
                    <h2 style="margin: 0; font-size: var(--font-size-xl);">${user.username}</h2>
                    <div class="mini" style="margin-top: var(--space-xs);">
                      <i class="fa-regular fa-envelope"></i> ${user.email}
                    </div>
                  </div>
                </div>

                <!-- Stats -->
                <div class="profile-stats">
                  <div class="stat-item">
                    <div class="stat-value">${stats.reviewCount}</div>
                    <div class="stat-label">Reviews</div>
                  </div>
                  <div class="stat-item">
                    <div class="stat-value">${stats.forumCount}</div>
                    <div class="stat-label">Forum Posts</div>
                  </div>
                </div>
              </div>
            </div>
          </section>

          <!-- My Reviews -->
          <section class="panel">
            <div class="pad">
              <div class="row">
                <h2 style="margin: 0; font-size: var(--font-size-lg);">
                  <i class="fa-solid fa-star" style="color: var(--accent);"></i> My Reviews
                </h2>
                <a class="btn" href="${pageContext.request.contextPath}/index">
                  <i class="fa-solid fa-gamepad"></i> Browse games
                </a>
              </div>
              <div class="hr"></div>

              <div style="display: grid; gap: var(--space-md);">
                <c:forEach var="r" items="${myReviews}">
                  <article class="review-item">
                    <div class="review-header">
                      <div>
                        <strong>${r.gameName}</strong>
                        <div class="star-rating" style="margin-left: var(--space-sm); display: inline-flex;">
                          <c:forEach begin="1" end="5" var="star">
                            <c:choose>
                              <c:when test="${star <= r.rating}">
                                <i class="fa-solid fa-star" style="font-size: 0.75rem;"></i>
                              </c:when>
                              <c:otherwise>
                                <i class="fa-regular fa-star star-empty" style="font-size: 0.75rem;"></i>
                              </c:otherwise>
                            </c:choose>
                          </c:forEach>
                        </div>
                      </div>
                      <a class="btn" href="${pageContext.request.contextPath}/game?id=${r.gameId}">
                        <i class="fa-solid fa-arrow-right"></i> Open
                      </a>
                    </div>
                    <div class="review-content">${r.reviewText}</div>
                  </article>
                </c:forEach>

                <c:if test="${empty myReviews}">
                  <div class="empty-state">
                    <i class="fa-regular fa-star"></i>
                    <p>You haven't written any reviews yet.</p>
                    <a class="btn mt-md" href="${pageContext.request.contextPath}/index">
                      <i class="fa-solid fa-gamepad"></i> Explore games
                    </a>
                  </div>
                </c:if>
              </div>
            </div>
          </section>
        </div>
      </main>

      <jsp:include page="/WEB-INF/includes/chat.jspf" />
      <jsp:include page="/WEB-INF/includes/footer.jspf" />
      <script src="${pageContext.request.contextPath}/assets/app.js"></script>
    </body>

    </html>

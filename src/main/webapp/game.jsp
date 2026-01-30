<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
      <meta charset="UTF-8" />
      <meta name="viewport" content="width=device-width, initial-scale=1.0" />
      <meta name="description" content="View details, reviews, and forum discussions for ${game.name} on GameJab." />
      <title>GameJab •
        <c:out value="${game.name}" default="Game Details" />
      </title>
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
        <c:if test="${empty game}">
          <div class="panel mt-lg">
            <div class="pad">
              <div class="msg bad">
                <i class="fa-solid fa-circle-exclamation"></i> Game not found. It may have been removed or the link is
                incorrect.
              </div>
              <a class="btn mt-md" href="${pageContext.request.contextPath}/index">
                <i class="fa-solid fa-arrow-left"></i> Back to Games
              </a>
            </div>
          </div>
        </c:if>

        <c:if test="${not empty game}">
          <div class="split" style="margin-top: var(--space-xl);">
            <!-- Main Content -->
            <div class="panel">
              <div class="pad">
                <!-- Game Header -->
                <div class="tag">
                  <span class="pill"><i class="fa-solid fa-tag"></i> ${game.genre}</span>
                  <span class="pill"><i class="fa-regular fa-calendar"></i> ${game.releaseYear}</span>
                </div>
                <h1 style="margin: var(--space-md) 0 var(--space-sm);">${game.name}</h1>
                <p style="margin: 0; color: var(--text-muted); line-height: 1.7;">${game.description}</p>

                <!-- Action Buttons -->
                <div class="row" style="margin-top: var(--space-lg);">
                  <div class="row" style="gap: var(--space-sm);">
                    <c:if test="${not empty game.ignLink}">
                      <a class="btn" href="${game.ignLink}" target="_blank" rel="noreferrer">
                        <i class="fa-solid fa-arrow-up-right-from-square"></i> IGN
                      </a>
                    </c:if>
                    <c:if test="${not empty game.steamLink}">
                      <a class="btn" href="${game.steamLink}" target="_blank" rel="noreferrer">
                        <i class="fa-brands fa-steam"></i> Steam
                      </a>
                    </c:if>
                  </div>
                  <a class="btn primary" href="${pageContext.request.contextPath}/forum?gameId=${game.id}">
                    <i class="fa-solid fa-comments"></i> Game Forum
                  </a>
                </div>

                <div class="hr"></div>

                <!-- Reviews Section -->
                <div class="row">
                  <h2 style="margin: 0; font-size: var(--font-size-xl);">
                    <i class="fa-solid fa-star" style="color: var(--accent);"></i> Reviews
                  </h2>
                  <c:choose>
                    <c:when test="${not empty sessionScope.userId}">
                      <a class="btn primary" href="${pageContext.request.contextPath}/review?gameId=${game.id}"
                        id="write-review-btn">
                        <i class="fa-solid fa-pen"></i> ${hasMyReview ? "Edit my review" : "Write a review"}
                      </a>
                    </c:when>
                    <c:otherwise>
                      <a class="btn" href="${pageContext.request.contextPath}/login">
                        <i class="fa-solid fa-right-to-bracket"></i> Login to review
                      </a>
                    </c:otherwise>
                  </c:choose>
                </div>

                <!-- Messages -->
                <c:if test="${not empty param.msg}">
                  <div class="msg ok mt-md">
                    <i class="fa-solid fa-circle-check"></i> ${param.msg}
                  </div>
                </c:if>
                <c:if test="${not empty param.err}">
                  <div class="msg bad mt-md">
                    <i class="fa-solid fa-circle-exclamation"></i> ${param.err}
                  </div>
                </c:if>

                <!-- Reviews List -->
                <div style="margin-top: var(--space-lg); display: grid; gap: var(--space-md);">
                  <c:forEach var="r" items="${reviews}">
                    <article class="review-item">
                      <div class="review-header">
                        <div>
                          <strong>${r.username}</strong>
                          <span class="mini" style="margin-left: var(--space-sm);">• ${r.createdAt}</span>
                        </div>
                        <div class="star-rating">
                          <c:forEach begin="1" end="5" var="star">
                            <c:choose>
                              <c:when test="${star <= r.rating}">
                                <i class="fa-solid fa-star"></i>
                              </c:when>
                              <c:otherwise>
                                <i class="fa-regular fa-star star-empty"></i>
                              </c:otherwise>
                            </c:choose>
                          </c:forEach>
                        </div>
                      </div>
                      <div class="review-content">${r.reviewText}</div>
                    </article>
                  </c:forEach>
                  <c:if test="${empty reviews}">
                    <div class="empty-state">
                      <i class="fa-regular fa-comment-dots"></i>
                      <p>No reviews yet. Be the first to share your thoughts!</p>
                    </div>
                  </c:if>
                </div>
              </div>
            </div>

            <!-- Sidebar -->
            <aside class="panel">
              <div class="pad">
                <div class="row">
                  <h3 style="margin: 0;">
                    <i class="fa-solid fa-message" style="color: var(--accent);"></i> Latest Posts
                  </h3>
                  <a class="btn" href="${pageContext.request.contextPath}/forum?gameId=${game.id}">View all</a>
                </div>
                <div class="hr"></div>
                <div style="display: grid; gap: var(--space-md);">
                  <c:forEach var="p" items="${forumPreview}">
                    <div class="msg">
                      <div><strong>${p.title}</strong></div>
                      <div class="mini">by ${p.username} • ${p.createdAt}</div>
                      <div
                        style="margin-top: var(--space-sm); color: var(--text-muted); font-size: var(--font-size-sm);">
                        ${p.contentShort}</div>
                    </div>
                  </c:forEach>
                  <c:if test="${empty forumPreview}">
                    <div class="empty-state" style="padding: var(--space-lg);">
                      <i class="fa-regular fa-comments"></i>
                      <p>No posts yet. Start the conversation!</p>
                    </div>
                  </c:if>
                </div>
              </div>
            </aside>
          </div>
        </c:if>
      </main>

      <jsp:include page="/WEB-INF/includes/chat.jspf" />
      <jsp:include page="/WEB-INF/includes/footer.jspf" />
      <script src="${pageContext.request.contextPath}/assets/app.js"></script>
    </body>

    </html>

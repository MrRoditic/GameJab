<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta name="description" content="GameJab - Discover and review your favorite games. Join the community, share opinions, and find your next gaming obsession." />
    <title>GameJab • Discover Your Next Obsession</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/styles.css" />
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" />
    <script>window.__ctx = "${pageContext.request.contextPath}";</script>
  </head>
  <body>
    <jsp:include page="/WEB-INF/includes/topbar.jspf" />

    <main class="container">
      <!-- Hero Section -->
      <section class="hero">
        <h1>Find your next obsession</h1>
        <p>Explore popular games, drop a review, and hang out in the forums. Your gaming community awaits.</p>
        <div class="row">
          <a class="btn primary" href="${pageContext.request.contextPath}/forum">
            <i class="fa-solid fa-comments"></i> Jump into Forum
          </a>
          <a class="btn" href="https://www.ign.com/games" target="_blank" rel="noreferrer">
            <i class="fa-solid fa-arrow-up-right-from-square"></i> Browse IGN
          </a>
          <a class="btn" href="https://store.steampowered.com/" target="_blank" rel="noreferrer">
            <i class="fa-brands fa-steam"></i> Browse Steam
          </a>
        </div>
      </section>

      <!-- Messages -->
      <c:if test="${not empty param.msg}">
        <div class="msg ok mt-lg">
          <i class="fa-solid fa-circle-check"></i> ${param.msg}
        </div>
      </c:if>
      <c:if test="${not empty param.err}">
        <div class="msg bad mt-lg">
          <i class="fa-solid fa-circle-exclamation"></i> ${param.err}
        </div>
      </c:if>

      <!-- Games Section -->
      <div class="section-header">
        <h2><i class="fa-solid fa-fire" style="color: var(--accent);"></i> Popular Games</h2>
      </div>

      <c:choose>
        <c:when test="${not empty games}">
          <div class="grid">
            <c:forEach var="g" items="${games}">
              <a class="card" href="${pageContext.request.contextPath}/game?id=${g.id}" id="game-${g.id}">
                <div class="pad">
                  <div class="tag">
                    <span class="pill"><i class="fa-solid fa-tag"></i> ${g.genre}</span>
                    <span class="pill"><i class="fa-regular fa-calendar"></i> ${g.releaseYear}</span>
                  </div>
                  <h3>${g.name}</h3>
                  <p>${g.descriptionShort}</p>
                </div>
              </a>
            </c:forEach>
          </div>
        </c:when>
        <c:otherwise>
          <div class="empty-state">
            <i class="fa-solid fa-gamepad"></i>
            <p>No games found. Check back later!</p>
          </div>
        </c:otherwise>
      </c:choose>
    </main>

    <jsp:include page="/WEB-INF/includes/chat.jspf" />
    <jsp:include page="/WEB-INF/includes/footer.jspf" />
    <script src="${pageContext.request.contextPath}/assets/app.js"></script>
  </body>
</html>



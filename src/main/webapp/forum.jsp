<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
      <meta charset="UTF-8" />
      <meta name="viewport" content="width=device-width, initial-scale=1.0" />
      <meta name="description"
        content="Join the GameJab forum discussions. Share your gaming experiences and connect with fellow gamers." />
      <title>GameJab • Forum<c:if test="${not empty game}"> • ${game.name}</c:if>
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
        <div class="panel" style="margin-top: var(--space-xl);">
          <div class="pad">
            <!-- Header -->
            <div class="row">
              <h1 style="margin: 0; font-size: var(--font-size-2xl);">
                <i class="fa-solid fa-comments" style="color: var(--accent);"></i>
                <c:choose>
                  <c:when test="${not empty game}">Forum • ${game.name}</c:when>
                  <c:otherwise>Forum • Site-wide</c:otherwise>
                </c:choose>
              </h1>
              <c:if test="${not empty game}">
                <a class="btn" href="${pageContext.request.contextPath}/game?id=${game.id}">
                  <i class="fa-solid fa-arrow-left"></i> Back to game
                </a>
              </c:if>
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

            <div class="hr"></div>

            <!-- New Post Form -->
            <c:choose>
              <c:when test="${empty sessionScope.userId}">
                <div class="msg">
                  <i class="fa-solid fa-lock"></i>
                  Please login to post and reply.
                  <a class="btn" style="margin-left: var(--space-md);" href="${pageContext.request.contextPath}/login">
                    <i class="fa-solid fa-right-to-bracket"></i> Login
                  </a>
                </div>
              </c:when>
              <c:otherwise>
                <div style="margin-bottom: var(--space-lg);">
                  <h3 style="margin: 0 0 var(--space-md) 0; font-size: var(--font-size-lg);">
                    <i class="fa-solid fa-plus" style="color: var(--accent);"></i> Create a Post
                  </h3>
                  <form class="form" method="post" action="${pageContext.request.contextPath}/forum" id="new-post-form">
                    <input type="hidden" name="action" value="post" />
                    <c:if test="${not empty game}">
                      <input type="hidden" name="gameId" value="${game.id}" />
                    </c:if>
                    <div>
                      <label for="post-title">Title</label>
                      <input id="post-title" name="title" maxlength="140" required placeholder="What's on your mind?" />
                    </div>
                    <div>
                      <label for="post-content">Content</label>
                      <textarea id="post-content" name="content" maxlength="2000" required
                        placeholder="Share your thoughts, questions, or discoveries..."></textarea>
                    </div>
                    <div>
                      <button class="btn primary" type="submit">
                        <i class="fa-solid fa-paper-plane"></i> Post
                      </button>
                    </div>
                  </form>
                </div>
                <div class="hr"></div>
              </c:otherwise>
            </c:choose>

            <!-- Posts List -->
            <div style="display: grid; gap: var(--space-lg);">
              <c:forEach var="p" items="${posts}">
                <article class="forum-post" id="post-${p.id}">
                  <div class="post-header">
                    <div class="row">
                      <div>
                        <h3 class="post-title">${p.title}</h3>
                        <div class="post-meta">
                          <i class="fa-regular fa-user"></i> ${p.username}
                          <span style="margin: 0 var(--space-xs);">•</span>
                          <i class="fa-regular fa-clock"></i> ${p.createdAt}
                        </div>
                      </div>
                      <span class="pill">
                        <i class="fa-regular fa-comment"></i> ${p.replyCount} replies
                      </span>
                    </div>
                  </div>
                  <div class="post-content">${p.content}</div>

                  <!-- Replies -->
                  <c:if test="${not empty p.replies}">
                    <div class="hr"></div>
                    <div style="display: grid; gap: var(--space-sm);">
                      <c:forEach var="r" items="${p.replies}">
                        <div class="reply">
                          <div class="reply-meta">
                            <strong>${r.username}</strong> • ${r.createdAt}
                          </div>
                          <div style="color: var(--text);">${r.content}</div>
                        </div>
                      </c:forEach>
                    </div>
                  </c:if>

                  <!-- Reply Form -->
                  <c:if test="${not empty sessionScope.userId}">
                    <div class="hr"></div>
                    <form class="form" method="post" action="${pageContext.request.contextPath}/forum">
                      <input type="hidden" name="action" value="reply" />
                      <input type="hidden" name="postId" value="${p.id}" />
                      <c:if test="${not empty game}">
                        <input type="hidden" name="gameId" value="${game.id}" />
                      </c:if>
                      <div>
                        <label for="reply-${p.id}">Reply to this post</label>
                        <textarea id="reply-${p.id}" name="content" maxlength="1200" required
                          placeholder="Add your reply..." style="min-height: 80px;"></textarea>
                      </div>
                      <div>
                        <button class="btn" type="submit">
                          <i class="fa-solid fa-reply"></i> Reply
                        </button>
                      </div>
                    </form>
                  </c:if>
                </article>
              </c:forEach>

              <c:if test="${empty posts}">
                <div class="empty-state">
                  <i class="fa-regular fa-comments"></i>
                  <p>No posts yet. Be the first to start a discussion!</p>
                </div>
              </c:if>
            </div>
          </div>
        </div>
      </main>

      <jsp:include page="/WEB-INF/includes/chat.jspf" />
      <jsp:include page="/WEB-INF/includes/footer.jspf" />
      <script src="${pageContext.request.contextPath}/assets/app.js"></script>
    </body>

    </html>

.class public final Lhj/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u001aC\u0010\u000c\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0014\u0008\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a,\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;",
        "Landroid/content/Context;",
        "context",
        "Landroid/graphics/Bitmap;",
        "thumbnail",
        "",
        "shortcutId",
        "Lkotlin/Function1;",
        "Landroid/content/Intent;",
        "",
        "configureIntent",
        "Lm2/c;",
        "e",
        "(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lm2/c;",
        "Landroidx/core/graphics/drawable/IconCompat;",
        "c",
        "(Landroid/content/Context;)Landroidx/core/graphics/drawable/IconCompat;",
        "Lcom/roblox/client/ossearch/e;",
        "cache",
        "Lav/l0;",
        "ioDispatcher",
        "Lhj/h;",
        "d",
        "(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Lcom/roblox/client/ossearch/e;Lav/l0;Landroid/content/Context;Leu/b;)Ljava/lang/Object;",
        "",
        "b",
        "(Landroid/content/Context;)I",
        "NativeShell_googleProdRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic a(Landroid/content/Intent;)Lkotlin/Unit;
    .locals 0

    invoke-static {p0}, Lhj/c;->g(Landroid/content/Intent;)Lkotlin/Unit;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Landroid/content/Context;)I
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lm2/e;->b(Landroid/content/Context;)I

    move-result v0

    const/4 v1, 0x1

    invoke-static {p0, v1}, Lm2/e;->f(Landroid/content/Context;I)Ljava/util/List;

    move-result-object p0

    const-string v1, "getShortcuts(...)"

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/util/Collection;

    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result p0

    sub-int/2addr v0, p0

    return v0
.end method

.method public static final c(Landroid/content/Context;)Landroidx/core/graphics/drawable/IconCompat;
    .locals 1

    sget v0, Lbh/q0;->a:I

    invoke-static {p0, v0}, Landroidx/core/graphics/drawable/IconCompat;->d(Landroid/content/Context;I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object p0

    const-string v0, "createWithResource(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final d(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Lcom/roblox/client/ossearch/e;Lav/l0;Landroid/content/Context;Leu/b;)Ljava/lang/Object;
    .locals 10
    .param p0    # Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/roblox/client/ossearch/e;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lav/l0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Leu/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;",
            "Lcom/roblox/client/ossearch/e;",
            "Lav/l0;",
            "Landroid/content/Context;",
            "Leu/b<",
            "-",
            "Lhj/h;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    instance-of v0, p4, Lhj/c$a;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lhj/c$a;

    iget v1, v0, Lhj/c$a;->C:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lhj/c$a;->C:I

    goto :goto_0

    :cond_0
    new-instance v0, Lhj/c$a;

    invoke-direct {v0, p4}, Lhj/c$a;-><init>(Leu/b;)V

    :goto_0
    iget-object p4, v0, Lhj/c$a;->B:Ljava/lang/Object;

    invoke-static {}, Lfu/c;->e()Ljava/lang/Object;

    move-result-object v1

    iget v2, v0, Lhj/c$a;->C:I

    const/4 v3, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v7, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, Lhj/c$a;->z:Ljava/lang/Object;

    check-cast p0, Landroid/graphics/Bitmap;

    iget-object p0, v0, Lhj/c$a;->y:Ljava/lang/Object;

    check-cast p0, Landroid/graphics/Bitmap;

    iget-object p1, v0, Lhj/c$a;->x:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Bitmap;

    iget-object p1, v0, Lhj/c$a;->w:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    iget-object p1, v0, Lhj/c$a;->v:Ljava/lang/Object;

    check-cast p1, Lav/l0;

    iget-object p1, v0, Lhj/c$a;->u:Ljava/lang/Object;

    check-cast p1, Lcom/roblox/client/ossearch/e;

    iget-object p1, v0, Lhj/c$a;->t:Ljava/lang/Object;

    check-cast p1, Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;

    invoke-static {p4}, Lzt/o;->b(Ljava/lang/Object;)V

    move-object v6, p0

    goto/16 :goto_4

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lhj/c$a;->x:Ljava/lang/Object;

    check-cast p0, Landroid/graphics/Bitmap;

    iget-object p1, v0, Lhj/c$a;->w:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    iget-object p2, v0, Lhj/c$a;->v:Ljava/lang/Object;

    check-cast p2, Lav/l0;

    iget-object p3, v0, Lhj/c$a;->u:Ljava/lang/Object;

    check-cast p3, Lcom/roblox/client/ossearch/e;

    iget-object v2, v0, Lhj/c$a;->t:Ljava/lang/Object;

    check-cast v2, Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;

    invoke-static {p4}, Lzt/o;->b(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-object p0, v0, Lhj/c$a;->w:Ljava/lang/Object;

    move-object p3, p0

    check-cast p3, Landroid/content/Context;

    iget-object p0, v0, Lhj/c$a;->v:Ljava/lang/Object;

    move-object p2, p0

    check-cast p2, Lav/l0;

    iget-object p0, v0, Lhj/c$a;->u:Ljava/lang/Object;

    move-object p1, p0

    check-cast p1, Lcom/roblox/client/ossearch/e;

    iget-object p0, v0, Lhj/c$a;->t:Ljava/lang/Object;

    check-cast p0, Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;

    invoke-static {p4}, Lzt/o;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p4}, Lzt/o;->b(Ljava/lang/Object;)V

    new-instance p4, Lhj/c$b;

    invoke-direct {p4, p1, p0, v6}, Lhj/c$b;-><init>(Lcom/roblox/client/ossearch/e;Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Leu/b;)V

    iput-object p0, v0, Lhj/c$a;->t:Ljava/lang/Object;

    iput-object p1, v0, Lhj/c$a;->u:Ljava/lang/Object;

    iput-object p2, v0, Lhj/c$a;->v:Ljava/lang/Object;

    iput-object p3, v0, Lhj/c$a;->w:Ljava/lang/Object;

    iput v7, v0, Lhj/c$a;->C:I

    invoke-static {p2, p4, v0}, Lav/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_5

    goto/16 :goto_3

    :cond_5
    :goto_1
    check-cast p4, Landroid/graphics/Bitmap;

    if-eqz p4, :cond_6

    new-instance p0, Lhj/h;

    invoke-direct {p0, p4, v7}, Lhj/h;-><init>(Landroid/graphics/Bitmap;Z)V

    return-object p0

    :cond_6
    sget-object v2, Lrj/b0;->a:Lrj/b0;

    invoke-virtual {p0}, Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;->getThumbnailUrl()Ljava/lang/String;

    move-result-object v7

    iput-object p0, v0, Lhj/c$a;->t:Ljava/lang/Object;

    iput-object p1, v0, Lhj/c$a;->u:Ljava/lang/Object;

    iput-object p2, v0, Lhj/c$a;->v:Ljava/lang/Object;

    invoke-static {p3}, Lgu/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v0, Lhj/c$a;->w:Ljava/lang/Object;

    invoke-static {p4}, Lgu/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    iput-object v8, v0, Lhj/c$a;->x:Ljava/lang/Object;

    iput v5, v0, Lhj/c$a;->C:I

    invoke-virtual {v2, p3, v7, v0}, Lrj/b0;->a(Landroid/content/Context;Ljava/lang/String;Leu/b;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_7

    goto :goto_3

    :cond_7
    move-object v9, v2

    move-object v2, p0

    move-object p0, p4

    move-object p4, v9

    move-object v9, p3

    move-object p3, p1

    move-object p1, v9

    :goto_2
    check-cast p4, Landroid/graphics/Bitmap;

    if-eqz p4, :cond_9

    new-instance v5, Lhj/c$c;

    invoke-direct {v5, p3, v2, p4, v6}, Lhj/c$c;-><init>(Lcom/roblox/client/ossearch/e;Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/graphics/Bitmap;Leu/b;)V

    invoke-static {v2}, Lgu/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v0, Lhj/c$a;->t:Ljava/lang/Object;

    invoke-static {p3}, Lgu/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    iput-object p3, v0, Lhj/c$a;->u:Ljava/lang/Object;

    invoke-static {p2}, Lgu/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    iput-object p3, v0, Lhj/c$a;->v:Ljava/lang/Object;

    invoke-static {p1}, Lgu/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, v0, Lhj/c$a;->w:Ljava/lang/Object;

    invoke-static {p0}, Lgu/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    iput-object p0, v0, Lhj/c$a;->x:Ljava/lang/Object;

    iput-object p4, v0, Lhj/c$a;->y:Ljava/lang/Object;

    invoke-static {p4}, Lgu/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    iput-object p0, v0, Lhj/c$a;->z:Ljava/lang/Object;

    iput v3, v0, Lhj/c$a;->A:I

    iput v4, v0, Lhj/c$a;->C:I

    invoke-static {p2, v5, v0}, Lav/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_8

    :goto_3
    return-object v1

    :cond_8
    move-object v6, p4

    :cond_9
    :goto_4
    new-instance p0, Lhj/h;

    invoke-direct {p0, v6, v3}, Lhj/h;-><init>(Landroid/graphics/Bitmap;Z)V

    return-object p0
.end method

.method public static final e(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lm2/c;
    .locals 3
    .param p0    # Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Bitmap;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;",
            "Landroid/content/Context;",
            "Landroid/graphics/Bitmap;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/content/Intent;",
            "Lkotlin/Unit;",
            ">;)",
            "Lm2/c;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "shortcutId"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configureIntent"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;->getDeeplinkUrl()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    move-result-object v0

    const-string v1, "joinAttemptOrigin"

    const-string v2, "AndroidSearch"

    invoke-virtual {v0, v1, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object v0

    new-instance v1, Lm2/c$b;

    invoke-direct {v1, p1, p3}, Lm2/c$b;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;->getRankingHint()I

    move-result p3

    invoke-virtual {v1, p3}, Lm2/c$b;->g(I)Lm2/c$b;

    move-result-object p3

    if-eqz p2, :cond_0

    invoke-static {p2}, Landroidx/core/graphics/drawable/IconCompat;->b(Landroid/graphics/Bitmap;)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object p2

    if-nez p2, :cond_1

    :cond_0
    invoke-virtual {p0}, Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;->getId()Ljava/lang/String;

    move-result-object p2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Failed to fetch thumbnail for experience "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ". Falling back to launcher icon."

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v1, "OSSearch"

    invoke-static {v1, p2}, Lok/q;->h(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {p1}, Lhj/c;->c(Landroid/content/Context;)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object p2

    :cond_1
    if-eqz p2, :cond_2

    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {p3, p2}, Lm2/c$b;->c(Landroidx/core/graphics/drawable/IconCompat;)Lm2/c$b;

    :cond_2
    invoke-virtual {p0}, Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;->getTitle()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p3, p0}, Lm2/c$b;->h(Ljava/lang/CharSequence;)Lm2/c$b;

    move-result-object p0

    new-instance p1, Landroid/content/Intent;

    const-string p2, "android.intent.action.VIEW"

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-interface {p4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0, p1}, Lm2/c$b;->d(Landroid/content/Intent;)Lm2/c$b;

    move-result-object p0

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lm2/c$b;->f(Z)Lm2/c$b;

    move-result-object p0

    invoke-virtual {p0}, Lm2/c$b;->a()Lm2/c;

    move-result-object p0

    const-string p1, "build(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static synthetic f(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lm2/c;
    .locals 0

    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_0

    invoke-virtual {p0}, Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;->getId()Ljava/lang/String;

    move-result-object p3

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    new-instance p4, Lhj/b;

    invoke-direct {p4}, Lhj/b;-><init>()V

    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Lhj/c;->e(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lm2/c;

    move-result-object p0

    return-object p0
.end method

.method public static final g(Landroid/content/Intent;)Lkotlin/Unit;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

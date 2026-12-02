.class public final Leh/q$f;
.super Lgu/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Leh/q;->m(Luh/a;Ljava/util/List;Leu/b;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgu/f;
    c = "com.roblox.client.analytics.EventUploadWorker"
    f = "EventUploadWorker.kt"
    l = {
        0xd1,
        0xd8,
        0xe0,
        0xe5,
        0xec,
        0xf3,
        0xfa
    }
    m = "sendUploadRequest"
    v = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public A:Ljava/lang/Object;

.field public B:Ljava/lang/Object;

.field public C:Ljava/lang/Object;

.field public D:Z

.field public E:I

.field public F:I

.field public G:I

.field public synthetic H:Ljava/lang/Object;

.field public final synthetic I:Leh/q;

.field public J:I

.field public t:Ljava/lang/Object;

.field public u:Ljava/lang/Object;

.field public v:Ljava/lang/Object;

.field public w:Ljava/lang/Object;

.field public x:Ljava/lang/Object;

.field public y:Ljava/lang/Object;

.field public z:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Leh/q;Leu/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Leh/q;",
            "Leu/b<",
            "-",
            "Leh/q$f;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Leh/q$f;->I:Leh/q;

    invoke-direct {p0, p2}, Lgu/d;-><init>(Leu/b;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    iput-object p1, p0, Leh/q$f;->H:Ljava/lang/Object;

    iget p1, p0, Leh/q$f;->J:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Leh/q$f;->J:I

    iget-object p1, p0, Leh/q$f;->I:Leh/q;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0, p0}, Leh/q;->g(Leh/q;Luh/a;Ljava/util/List;Leu/b;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

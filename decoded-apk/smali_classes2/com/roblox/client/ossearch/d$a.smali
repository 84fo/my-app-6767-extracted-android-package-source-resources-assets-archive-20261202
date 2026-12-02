.class public final Lcom/roblox/client/ossearch/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/roblox/client/ossearch/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/roblox/client/ossearch/d$a;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Lcom/roblox/client/ossearch/d;",
        "a",
        "(Landroid/content/Context;)Lcom/roblox/client/ossearch/d;",
        "b",
        "Lcom/roblox/client/ossearch/d;",
        "current",
        "NativeShell_googleProdRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic a:Lcom/roblox/client/ossearch/d$a;

.field public static volatile b:Lcom/roblox/client/ossearch/d;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/roblox/client/ossearch/d$a;

    invoke-direct {v0}, Lcom/roblox/client/ossearch/d$a;-><init>()V

    sput-object v0, Lcom/roblox/client/ossearch/d$a;->a:Lcom/roblox/client/ossearch/d$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)Lcom/roblox/client/ossearch/d;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/roblox/client/ossearch/d$a;->b:Lcom/roblox/client/ossearch/d;

    if-nez v0, :cond_1

    sget-object v0, Lcom/roblox/client/ossearch/c;->b:Lcom/roblox/client/ossearch/c;

    invoke-virtual {v0, p1}, Lcom/roblox/client/ossearch/c;->i(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lhj/a;->b:Lhj/a;

    :goto_0
    sput-object v0, Lcom/roblox/client/ossearch/d$a;->b:Lcom/roblox/client/ossearch/d;

    :cond_1
    return-object v0
.end method

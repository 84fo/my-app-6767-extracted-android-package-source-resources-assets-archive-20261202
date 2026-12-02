.class public final Lul/l;
.super Landroid/telecom/Connection;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\tJ\u000f\u0010\u000c\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\r\u0010\tJ\r\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\tJ\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lul/l;",
        "Landroid/telecom/Connection;",
        "",
        "callId",
        "callerName",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "onShowIncomingCallUi",
        "()V",
        "onAnswer",
        "onReject",
        "onDisconnect",
        "onAbort",
        "a",
        "",
        "cause",
        "b",
        "(I)V",
        "Ljava/lang/String;",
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


# instance fields
.field public final a:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "callId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callerName"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Landroid/telecom/Connection;-><init>()V

    iput-object p1, p0, Lul/l;->a:Ljava/lang/String;

    const/16 v0, 0x80

    invoke-virtual {p0, v0}, Landroid/telecom/Connection;->setConnectionProperties(I)V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/telecom/Connection;->setAudioModeIsVoip(Z)V

    sget-object v1, Lcom/roblox/protocols/calling/a;->a:Lcom/roblox/protocols/calling/a;

    invoke-virtual {v1, p1}, Lcom/roblox/protocols/calling/a;->b(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, Landroid/telecom/Connection;->setAddress(Landroid/net/Uri;I)V

    invoke-virtual {p0, p2, v0}, Landroid/telecom/Connection;->setCallerDisplayName(Ljava/lang/String;I)V

    invoke-virtual {p0}, Landroid/telecom/Connection;->setRinging()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    invoke-virtual {p0}, Landroid/telecom/Connection;->getState()I

    move-result v0

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Landroid/telecom/Connection;->getState()I

    move-result v0

    const/4 v1, 0x6

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Landroid/telecom/Connection;->setActive()V

    :cond_0
    return-void
.end method

.method public final b(I)V
    .locals 2

    invoke-virtual {p0}, Landroid/telecom/Connection;->getState()I

    move-result v0

    const/4 v1, 0x6

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Landroid/telecom/DisconnectCause;

    invoke-direct {v0, p1}, Landroid/telecom/DisconnectCause;-><init>(I)V

    invoke-virtual {p0, v0}, Landroid/telecom/Connection;->setDisconnected(Landroid/telecom/DisconnectCause;)V

    invoke-virtual {p0}, Landroid/telecom/Connection;->destroy()V

    sget-object p1, Lcom/roblox/protocols/calling/a;->a:Lcom/roblox/protocols/calling/a;

    iget-object v0, p0, Lul/l;->a:Ljava/lang/String;

    invoke-virtual {p1, v0, p0}, Lcom/roblox/protocols/calling/a;->e(Ljava/lang/String;Lul/l;)V

    return-void
.end method

.method public onAbort()V
    .locals 2

    const/4 v0, 0x4

    invoke-virtual {p0, v0}, Lul/l;->b(I)V

    sget-object v0, Lcom/roblox/protocols/calling/CallingHandler;->INSTANCE:Lcom/roblox/protocols/calling/CallingHandler;

    iget-object v1, p0, Lul/l;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/roblox/protocols/calling/CallingHandler;->onTelecomRefused$NativeShell_googleProdRelease(Ljava/lang/String;)V

    return-void
.end method

.method public onAnswer()V
    .locals 2

    sget-object v0, Lcom/roblox/protocols/calling/CallingHandler;->INSTANCE:Lcom/roblox/protocols/calling/CallingHandler;

    iget-object v1, p0, Lul/l;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/roblox/protocols/calling/CallingHandler;->answerCall$NativeShell_googleProdRelease(Ljava/lang/String;)V

    return-void
.end method

.method public onDisconnect()V
    .locals 2

    sget-object v0, Lcom/roblox/protocols/calling/CallingHandler;->INSTANCE:Lcom/roblox/protocols/calling/CallingHandler;

    iget-object v1, p0, Lul/l;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/roblox/protocols/calling/CallingHandler;->declineCall$NativeShell_googleProdRelease(Ljava/lang/String;)V

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lul/l;->b(I)V

    return-void
.end method

.method public onReject()V
    .locals 2

    sget-object v0, Lcom/roblox/protocols/calling/CallingHandler;->INSTANCE:Lcom/roblox/protocols/calling/CallingHandler;

    iget-object v1, p0, Lul/l;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/roblox/protocols/calling/CallingHandler;->declineCall$NativeShell_googleProdRelease(Ljava/lang/String;)V

    const/4 v0, 0x6

    invoke-virtual {p0, v0}, Lul/l;->b(I)V

    return-void
.end method

.method public onShowIncomingCallUi()V
    .locals 2

    sget-object v0, Lcom/roblox/protocols/calling/CallingHandler;->INSTANCE:Lcom/roblox/protocols/calling/CallingHandler;

    iget-object v1, p0, Lul/l;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/roblox/protocols/calling/CallingHandler;->showRing$NativeShell_googleProdRelease(Ljava/lang/String;)V

    return-void
.end method

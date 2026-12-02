.class public final synthetic Lcom/roblox/engine/jni/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:I

.field public final synthetic c:[I

.field public final synthetic d:[F


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;I[I[F)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/roblox/engine/jni/b;->a:Landroid/view/View;

    iput p2, p0, Lcom/roblox/engine/jni/b;->b:I

    iput-object p3, p0, Lcom/roblox/engine/jni/b;->c:[I

    iput-object p4, p0, Lcom/roblox/engine/jni/b;->d:[F

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lcom/roblox/engine/jni/b;->a:Landroid/view/View;

    iget v1, p0, Lcom/roblox/engine/jni/b;->b:I

    iget-object v2, p0, Lcom/roblox/engine/jni/b;->c:[I

    iget-object v3, p0, Lcom/roblox/engine/jni/b;->d:[F

    invoke-static {v0, v1, v2, v3}, Lcom/roblox/engine/jni/InputTraceBridge;->b(Landroid/view/View;I[I[F)V

    return-void
.end method

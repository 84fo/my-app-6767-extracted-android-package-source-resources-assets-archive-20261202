.class public final Lcom/roblox/engine/jni/InputTraceBridge;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000W\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0014\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0003*\u0001\u000f\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0007J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0007J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0008\u0010\u0018\u001a\u00020\u0012H\u0007J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007J \u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001aH\u0007J!\u0010!\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001aH\u0083 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0010\u00a8\u0006\""
    }
    d2 = {
        "Lcom/roblox/engine/jni/InputTraceBridge;",
        "",
        "<init>",
        "()V",
        "mainHandler",
        "Landroid/os/Handler;",
        "forwardingEnabled",
        "",
        "viewRef",
        "Ljava/lang/ref/WeakReference;",
        "Landroid/view/View;",
        "observedViewRef",
        "replayDownTime",
        "",
        "attachStateListener",
        "com/roblox/engine/jni/InputTraceBridge$attachStateListener$1",
        "Lcom/roblox/engine/jni/InputTraceBridge$attachStateListener$1;",
        "attach",
        "",
        "view",
        "detach",
        "onTouchEvent",
        "event",
        "Landroid/view/MotionEvent;",
        "enableTouchForwarding",
        "getViewMetrics",
        "",
        "injectTouchEvent",
        "action",
        "",
        "pointerIds",
        "",
        "coords",
        "nativeRecordTouchEvent",
        "robloxengine_commonDefaultProtectionRelease"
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
.field public static final INSTANCE:Lcom/roblox/engine/jni/InputTraceBridge;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final attachStateListener:Lcom/roblox/engine/jni/InputTraceBridge$attachStateListener$1;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static forwardingEnabled:Z

.field private static final mainHandler:Landroid/os/Handler;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static observedViewRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private static replayDownTime:J

.field private static volatile viewRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/roblox/engine/jni/InputTraceBridge;

    invoke-direct {v0}, Lcom/roblox/engine/jni/InputTraceBridge;-><init>()V

    sput-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->INSTANCE:Lcom/roblox/engine/jni/InputTraceBridge;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->mainHandler:Landroid/os/Handler;

    new-instance v0, Lcom/roblox/engine/jni/InputTraceBridge$attachStateListener$1;

    invoke-direct {v0}, Lcom/roblox/engine/jni/InputTraceBridge$attachStateListener$1;-><init>()V

    sput-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->attachStateListener:Lcom/roblox/engine/jni/InputTraceBridge$attachStateListener$1;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a()V
    .locals 0

    invoke-static {}, Lcom/roblox/engine/jni/InputTraceBridge;->enableTouchForwarding$lambda$0()V

    return-void
.end method

.method public static final synthetic access$getObservedViewRef$p()Ljava/lang/ref/WeakReference;
    .locals 1

    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->observedViewRef:Ljava/lang/ref/WeakReference;

    return-object v0
.end method

.method public static final synthetic access$getViewRef$p()Ljava/lang/ref/WeakReference;
    .locals 1

    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->viewRef:Ljava/lang/ref/WeakReference;

    return-object v0
.end method

.method public static final synthetic access$setViewRef$p(Ljava/lang/ref/WeakReference;)V
    .locals 0

    sput-object p0, Lcom/roblox/engine/jni/InputTraceBridge;->viewRef:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public static final attach(Landroid/view/View;)V
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "view"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->observedViewRef:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_0

    sget-object v1, Lcom/roblox/engine/jni/InputTraceBridge;->attachStateListener:Lcom/roblox/engine/jni/InputTraceBridge$attachStateListener$1;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->observedViewRef:Ljava/lang/ref/WeakReference;

    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->attachStateListener:Lcom/roblox/engine/jni/InputTraceBridge$attachStateListener$1;

    invoke-virtual {p0, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    sput-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->viewRef:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public static synthetic b(Landroid/view/View;I[I[F)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/roblox/engine/jni/InputTraceBridge;->injectTouchEvent$lambda$0(Landroid/view/View;I[I[F)V

    return-void
.end method

.method public static final detach(Landroid/view/View;)V
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "view"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->attachStateListener:Lcom/roblox/engine/jni/InputTraceBridge$attachStateListener$1;

    invoke-virtual {p0, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->observedViewRef:Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-ne v0, p0, :cond_1

    sput-object v1, Lcom/roblox/engine/jni/InputTraceBridge;->observedViewRef:Ljava/lang/ref/WeakReference;

    :cond_1
    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->viewRef:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    goto :goto_1

    :cond_2
    move-object v0, v1

    :goto_1
    if-ne v0, p0, :cond_3

    sput-object v1, Lcom/roblox/engine/jni/InputTraceBridge;->viewRef:Ljava/lang/ref/WeakReference;

    :cond_3
    return-void
.end method

.method public static final enableTouchForwarding()V
    .locals 2

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    sput-boolean v0, Lcom/roblox/engine/jni/InputTraceBridge;->forwardingEnabled:Z

    return-void

    :cond_0
    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->mainHandler:Landroid/os/Handler;

    new-instance v1, Lcom/roblox/engine/jni/a;

    invoke-direct {v1}, Lcom/roblox/engine/jni/a;-><init>()V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private static final enableTouchForwarding$lambda$0()V
    .locals 1

    const/4 v0, 0x1

    sput-boolean v0, Lcom/roblox/engine/jni/InputTraceBridge;->forwardingEnabled:Z

    return-void
.end method

.method public static final getViewMetrics()[F
    .locals 5
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->viewRef:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    const/4 v3, 0x3

    new-array v3, v3, [F

    const/4 v4, 0x0

    aput v1, v3, v4

    const/4 v1, 0x1

    aput v2, v3, v1

    const/4 v1, 0x2

    aput v0, v3, v1

    return-object v3

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final injectTouchEvent(I[I[F)Z
    .locals 3
    .param p1    # [I
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # [F
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "pointerIds"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "coords"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/roblox/engine/jni/InputTraceBridge;->viewRef:Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object v2

    if-nez v2, :cond_1

    return v1

    :cond_1
    new-instance v1, Lcom/roblox/engine/jni/b;

    invoke-direct {v1, v0, p0, p1, p2}, Lcom/roblox/engine/jni/b;-><init>(Landroid/view/View;I[I[F)V

    invoke-virtual {v2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    move-result p0

    return p0

    :cond_2
    :goto_0
    return v1
.end method

.method private static final injectTouchEvent$lambda$0(Landroid/view/View;I[I[F)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    sget-object v2, Lcom/roblox/engine/jni/InputTraceBridge;->viewRef:Ljava/lang/ref/WeakReference;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-ne v2, v0, :cond_5

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_3

    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v5

    move/from16 v7, p1

    and-int/lit16 v2, v7, 0xff

    if-nez v2, :cond_2

    sput-wide v5, Lcom/roblox/engine/jni/InputTraceBridge;->replayDownTime:J

    :cond_2
    array-length v2, v1

    new-array v9, v2, [Landroid/view/MotionEvent$PointerProperties;

    const/4 v3, 0x0

    move v4, v3

    :goto_1
    const/4 v8, 0x1

    if-ge v4, v2, :cond_3

    new-instance v10, Landroid/view/MotionEvent$PointerProperties;

    invoke-direct {v10}, Landroid/view/MotionEvent$PointerProperties;-><init>()V

    aget v11, v1, v4

    iput v11, v10, Landroid/view/MotionEvent$PointerProperties;->id:I

    iput v8, v10, Landroid/view/MotionEvent$PointerProperties;->toolType:I

    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    aput-object v10, v9, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_3
    array-length v2, v1

    new-array v10, v2, [Landroid/view/MotionEvent$PointerCoords;

    :goto_2
    if-ge v3, v2, :cond_4

    new-instance v4, Landroid/view/MotionEvent$PointerCoords;

    invoke-direct {v4}, Landroid/view/MotionEvent$PointerCoords;-><init>()V

    mul-int/lit8 v11, v3, 0x2

    aget v12, p3, v11

    iput v12, v4, Landroid/view/MotionEvent$PointerCoords;->x:F

    add-int/2addr v11, v8

    aget v11, p3, v11

    iput v11, v4, Landroid/view/MotionEvent$PointerCoords;->y:F

    const/high16 v11, 0x3f800000    # 1.0f

    iput v11, v4, Landroid/view/MotionEvent$PointerCoords;->pressure:F

    iput v11, v4, Landroid/view/MotionEvent$PointerCoords;->size:F

    sget-object v11, Lkotlin/Unit;->a:Lkotlin/Unit;

    aput-object v4, v10, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_4
    sget-wide v3, Lcom/roblox/engine/jni/InputTraceBridge;->replayDownTime:J

    array-length v8, v1

    const/16 v17, 0x1002

    const/16 v18, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/high16 v13, 0x3f800000    # 1.0f

    const/high16 v14, 0x3f800000    # 1.0f

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v3 .. v18}, Landroid/view/MotionEvent;->obtain(JJII[Landroid/view/MotionEvent$PointerProperties;[Landroid/view/MotionEvent$PointerCoords;IIFFIIII)Landroid/view/MotionEvent;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    :cond_5
    :goto_3
    return-void
.end method

.method private static final native nativeRecordTouchEvent(I[I[F)Z
.end method

.method public static final onTouchEvent(Landroid/view/MotionEvent;)V
    .locals 6
    .param p0    # Landroid/view/MotionEvent;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "event"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    sget-boolean v0, Lcom/roblox/engine/jni/InputTraceBridge;->forwardingEnabled:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    new-array v1, v0, [I

    mul-int/lit8 v2, v0, 0x2

    new-array v2, v2, [F

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_1

    invoke-virtual {p0, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v4

    aput v4, v1, v3

    mul-int/lit8 v4, v3, 0x2

    invoke-virtual {p0, v3}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    aput v5, v2, v4

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {p0, v3}, Landroid/view/MotionEvent;->getY(I)F

    move-result v5

    aput v5, v2, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getAction()I

    move-result p0

    invoke-static {p0, v1, v2}, Lcom/roblox/engine/jni/InputTraceBridge;->nativeRecordTouchEvent(I[I[F)Z

    move-result p0

    sput-boolean p0, Lcom/roblox/engine/jni/InputTraceBridge;->forwardingEnabled:Z

    return-void
.end method

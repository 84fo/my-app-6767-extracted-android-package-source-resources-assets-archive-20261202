.class public Lei/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/os/BatteryManager;

.field public final c:Ljava/util/concurrent/ScheduledExecutorService;

.field public d:Ljava/util/concurrent/ScheduledFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lei/h;

    invoke-direct {v0}, Lei/h;-><init>()V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    iput-object v0, p0, Lei/i;->c:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p1, p0, Lei/i;->a:Landroid/content/Context;

    const-string v0, "batterymanager"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/BatteryManager;

    iput-object p1, p0, Lei/i;->b:Landroid/os/BatteryManager;

    return-void
.end method

.method public static synthetic a(Lei/i;)V
    .locals 0

    invoke-virtual {p0}, Lei/i;->h()V

    return-void
.end method

.method public static synthetic b(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 3

    new-instance v0, Ljava/lang/Thread;

    invoke-direct {v0, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "BatteryStatusObserver-"

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {p0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    const/4 p0, 0x1

    invoke-virtual {v0, p0}, Ljava/lang/Thread;->setDaemon(Z)V

    return-object v0
.end method

.method public static c(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 1

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static e(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;
    .locals 1

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/high16 v0, -0x80000000

    invoke-virtual {p0, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p0

    if-eq p0, v0, :cond_0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static g(Ljava/lang/Integer;)Lcom/roblox/engine/jni/model/BatteryStatus$b;
    .locals 6

    if-nez p0, :cond_0

    sget-object p0, Lcom/roblox/engine/jni/model/BatteryStatus$b;->c:Lcom/roblox/engine/jni/model/BatteryStatus$b;

    return-object p0

    :cond_0
    invoke-static {}, Lcom/roblox/engine/jni/model/BatteryStatus$b;->values()[Lcom/roblox/engine/jni/model/BatteryStatus$b;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, v0, v2

    iget v4, v3, Lcom/roblox/engine/jni/model/BatteryStatus$b;->b:I

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v4, v5, :cond_1

    return-object v3

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    sget-object p0, Lcom/roblox/engine/jni/model/BatteryStatus$b;->c:Lcom/roblox/engine/jni/model/BatteryStatus$b;

    return-object p0
.end method


# virtual methods
.method public final d(I)Ljava/lang/Integer;
    .locals 4

    iget-object v0, p0, Lei/i;->b:Landroid/os/BatteryManager;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroid/os/BatteryManager;->getLongProperty(I)J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    long-to-int p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final f(I)Ljava/lang/Long;
    .locals 4

    iget-object v0, p0, Lei/i;->b:Landroid/os/BatteryManager;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroid/os/BatteryManager;->getLongProperty(I)J

    move-result-wide v0

    const-wide/high16 v2, -0x8000000000000000L

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final h()V
    .locals 6

    iget-object v0, p0, Lei/i;->a:Landroid/content/Context;

    new-instance v1, Landroid/content/IntentFilter;

    const-string v2, "android.intent.action.BATTERY_CHANGED"

    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v1, Lcom/roblox/engine/jni/model/BatteryStatus;

    invoke-direct {v1}, Lcom/roblox/engine/jni/model/BatteryStatus;-><init>()V

    const/4 v2, 0x1

    invoke-virtual {p0, v2}, Lei/i;->d(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->chargeCounter:Ljava/lang/Integer;

    const/4 v2, 0x2

    invoke-virtual {p0, v2}, Lei/i;->d(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    const v3, 0xa410

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v2

    if-ge v2, v3, :cond_1

    iget-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    mul-int/lit16 v2, v2, 0x3e8

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    :cond_1
    const/4 v2, 0x3

    invoke-virtual {p0, v2}, Lei/i;->d(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentAverage:Ljava/lang/Integer;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v2

    if-ge v2, v3, :cond_2

    iget-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentAverage:Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    mul-int/lit16 v2, v2, 0x3e8

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentAverage:Ljava/lang/Integer;

    :cond_2
    const/4 v2, 0x5

    invoke-virtual {p0, v2}, Lei/i;->f(I)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->energyCounter:Ljava/lang/Long;

    const-string v2, "status"

    invoke-static {v0, v2}, Lei/i;->e(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v2}, Lcom/roblox/engine/jni/model/BatteryStatus$c;->b(Ljava/lang/Integer;)Lcom/roblox/engine/jni/model/BatteryStatus$c;

    move-result-object v2

    iget v3, v2, Lcom/roblox/engine/jni/model/BatteryStatus$c;->a:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->status:Ljava/lang/Integer;

    const-string v3, "plugged"

    invoke-static {v0, v3}, Lei/i;->e(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v3}, Lei/i;->g(Ljava/lang/Integer;)Lcom/roblox/engine/jni/model/BatteryStatus$b;

    move-result-object v3

    iget v4, v3, Lcom/roblox/engine/jni/model/BatteryStatus$b;->a:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->plugged:Ljava/lang/Integer;

    sget-object v4, Lcom/roblox/engine/jni/model/BatteryStatus$b;->d:Lcom/roblox/engine/jni/model/BatteryStatus$b;

    if-ne v3, v4, :cond_3

    iget-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-lez v4, :cond_4

    iget-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    neg-int v4, v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    iget-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentAverage:Ljava/lang/Integer;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    neg-int v4, v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentAverage:Ljava/lang/Integer;

    goto :goto_0

    :cond_3
    sget-object v4, Lcom/roblox/engine/jni/model/BatteryStatus$b;->c:Lcom/roblox/engine/jni/model/BatteryStatus$b;

    if-eq v3, v4, :cond_4

    iget-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-gez v4, :cond_4

    iget-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    neg-int v4, v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    iget-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentAverage:Ljava/lang/Integer;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    neg-int v4, v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentAverage:Ljava/lang/Integer;

    :cond_4
    :goto_0
    const-string v4, "level"

    invoke-static {v0, v4}, Lei/i;->e(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v4

    const-string v5, "scale"

    invoke-static {v0, v5}, Lei/i;->e(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v4, :cond_5

    if-eqz v5, :cond_5

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    mul-int/lit8 v4, v4, 0x64

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    div-int/2addr v4, v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->batteryPercentage:Ljava/lang/Integer;

    :cond_5
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1c

    if-lt v4, v5, :cond_6

    const-string v4, "battery_low"

    invoke-static {v0, v4}, Lei/i;->c(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->batteryLow:Ljava/lang/Boolean;

    :cond_6
    const-string v4, "voltage"

    invoke-static {v0, v4}, Lei/i;->e(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->voltage:Ljava/lang/Integer;

    const-string v4, "temperature"

    invoke-static {v0, v4}, Lei/i;->e(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_7

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    int-to-float v4, v4

    const/high16 v5, 0x41200000    # 10.0f

    div-float/2addr v4, v5

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->temperature:Ljava/lang/Float;

    :cond_7
    const-string v4, "technology"

    invoke-virtual {v0, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->technology:Ljava/lang/String;

    const-string v4, "health"

    invoke-static {v0, v4}, Lei/i;->e(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v4}, Lcom/roblox/engine/jni/model/BatteryStatus$a;->b(Ljava/lang/Integer;)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->health:Ljava/lang/Integer;

    const-string v4, "present"

    invoke-static {v0, v4}, Lei/i;->c(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->present:Ljava/lang/Boolean;

    iget-object v0, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    if-eqz v0, :cond_8

    iget-object v4, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->voltage:Ljava/lang/Integer;

    if-eqz v4, :cond_8

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-float v0, v0

    const/high16 v4, 0x447a0000    # 1000.0f

    div-float/2addr v0, v4

    iget-object v5, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->voltage:Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v5, v4

    mul-float/2addr v0, v5

    float-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->power:Ljava/lang/Integer;

    :cond_8
    iget-object v0, p0, Lei/i;->a:Landroid/content/Context;

    const-string v4, "power"

    invoke-virtual {v0, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/PowerManager;

    invoke-virtual {v0}, Landroid/os/PowerManager;->isPowerSaveMode()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->batterySaverMode:Ljava/lang/Boolean;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "perfdata battery "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->currentNow:Ljava/lang/Integer;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "uAmps "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, Lcom/roblox/engine/jni/model/BatteryStatus;->power:Ljava/lang/Integer;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "mW"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "rbx.perfdata"

    invoke-static {v2, v0}, Lok/q;->h(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {v1}, Lcom/roblox/engine/jni/NativeGLInterface;->reportBatteryStatus(Lcom/roblox/engine/jni/model/BatteryStatus;)V

    return-void
.end method

.method public i()V
    .locals 9

    invoke-virtual {p0}, Lei/i;->j()V

    const-string v0, "BatteryStatusObserver"

    const-string v1, "startObserving"

    invoke-static {v0, v1}, Lok/q;->h(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v2, p0, Lei/i;->c:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v3, Lei/g;

    invoke-direct {v3, p0}, Lei/g;-><init>(Lei/i;)V

    const-wide/16 v6, 0x3a98

    sget-object v8, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x0

    invoke-interface/range {v2 .. v8}, Ljava/util/concurrent/ScheduledExecutorService;->scheduleWithFixedDelay(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object v0

    iput-object v0, p0, Lei/i;->d:Ljava/util/concurrent/ScheduledFuture;

    return-void
.end method

.method public j()V
    .locals 2

    iget-object v0, p0, Lei/i;->d:Ljava/util/concurrent/ScheduledFuture;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    const/4 v0, 0x0

    iput-object v0, p0, Lei/i;->d:Ljava/util/concurrent/ScheduledFuture;

    :cond_0
    return-void
.end method

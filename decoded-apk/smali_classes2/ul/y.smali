.class public final synthetic Lul/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lcom/roblox/protocols/callingplatforminterface/generated/CallingStatus;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/roblox/protocols/callingplatforminterface/generated/CallingStatus;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lul/y;->a:Lcom/roblox/protocols/callingplatforminterface/generated/CallingStatus;

    iput-object p2, p0, Lul/y;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lul/y;->a:Lcom/roblox/protocols/callingplatforminterface/generated/CallingStatus;

    iget-object v1, p0, Lul/y;->b:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/roblox/protocols/calling/CallingHandler;->s(Lcom/roblox/protocols/callingplatforminterface/generated/CallingStatus;Ljava/lang/String;)Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method

.class public final synthetic Lul/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lul/a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lul/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lul/r;->a:Ljava/lang/String;

    iput-object p2, p0, Lul/r;->b:Lul/a;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lul/r;->a:Ljava/lang/String;

    iget-object v1, p0, Lul/r;->b:Lul/a;

    invoke-static {v0, v1}, Lcom/roblox/protocols/calling/CallingHandler;->r(Ljava/lang/String;Lul/a;)Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method

.class public final synthetic Leh/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Leh/q;


# direct methods
.method public synthetic constructor <init>(Leh/q;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Leh/p;->a:Leh/q;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Leh/p;->a:Leh/q;

    check-cast p1, Lcom/roblox/client/datastructures/NameValuePair;

    invoke-static {v0, p1}, Leh/q;->c(Leh/q;Lcom/roblox/client/datastructures/NameValuePair;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1
.end method

.class public final synthetic Lhj/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhj/d;->a:Landroid/content/Context;

    iput-object p2, p0, Lhj/d;->b:Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lhj/d;->a:Landroid/content/Context;

    iget-object v1, p0, Lhj/d;->b:Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;

    check-cast p1, Landroid/content/Intent;

    invoke-static {v0, v1, p1}, Lcom/roblox/client/ossearch/c;->e(Landroid/content/Context;Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/content/Intent;)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method

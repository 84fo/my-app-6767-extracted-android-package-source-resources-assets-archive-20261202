.class public final synthetic Lbh/a2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lbh/z1$i;


# direct methods
.method public synthetic constructor <init>(Lbh/z1$i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbh/a2;->a:Lbh/z1$i;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lbh/a2;->a:Lbh/z1$i;

    invoke-static {v0}, Lbh/z1$i;->c(Lbh/z1$i;)V

    return-void
.end method

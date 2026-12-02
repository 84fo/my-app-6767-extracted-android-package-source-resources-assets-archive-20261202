.class public final synthetic Lbh/s1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lbh/z1;

.field public final synthetic b:Lf4/v;


# direct methods
.method public synthetic constructor <init>(Lbh/z1;Lf4/v;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbh/s1;->a:Lbh/z1;

    iput-object p2, p0, Lbh/s1;->b:Lf4/v;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lbh/s1;->a:Lbh/z1;

    iget-object v1, p0, Lbh/s1;->b:Lf4/v;

    invoke-static {v0, v1}, Lbh/z1;->g2(Lbh/z1;Lf4/v;)V

    return-void
.end method

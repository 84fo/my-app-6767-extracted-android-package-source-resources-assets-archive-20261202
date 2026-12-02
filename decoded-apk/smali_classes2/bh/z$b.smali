.class public final Lbh/z$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbh/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final a:Lbh/z;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lbh/z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lbh/z;-><init>(Lbh/a0;)V

    sput-object v0, Lbh/z$b;->a:Lbh/z;

    return-void
.end method

.method public static bridge synthetic a()Lbh/z;
    .locals 1

    sget-object v0, Lbh/z$b;->a:Lbh/z;

    return-object v0
.end method

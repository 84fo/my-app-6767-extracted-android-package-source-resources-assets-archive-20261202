.class public final enum Lcom/roblox/protocols/calling/a$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/roblox/protocols/calling/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/roblox/protocols/calling/a$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0006\u0008\u0080\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/roblox/protocols/calling/a$a;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "a",
        "b",
        "c",
        "NativeShell_googleProdRelease"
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
.field public static final enum a:Lcom/roblox/protocols/calling/a$a;

.field public static final enum b:Lcom/roblox/protocols/calling/a$a;

.field public static final enum c:Lcom/roblox/protocols/calling/a$a;

.field public static final synthetic d:[Lcom/roblox/protocols/calling/a$a;

.field public static final synthetic e:Lhu/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/roblox/protocols/calling/a$a;

    const-string v1, "WAITING"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/roblox/protocols/calling/a$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/roblox/protocols/calling/a$a;->a:Lcom/roblox/protocols/calling/a$a;

    new-instance v0, Lcom/roblox/protocols/calling/a$a;

    const-string v1, "REFUSED"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/roblox/protocols/calling/a$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/roblox/protocols/calling/a$a;->b:Lcom/roblox/protocols/calling/a$a;

    new-instance v0, Lcom/roblox/protocols/calling/a$a;

    const-string v1, "UNAVAILABLE"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/roblox/protocols/calling/a$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/roblox/protocols/calling/a$a;->c:Lcom/roblox/protocols/calling/a$a;

    invoke-static {}, Lcom/roblox/protocols/calling/a$a;->a()[Lcom/roblox/protocols/calling/a$a;

    move-result-object v0

    sput-object v0, Lcom/roblox/protocols/calling/a$a;->d:[Lcom/roblox/protocols/calling/a$a;

    invoke-static {v0}, Lhu/b;->a([Ljava/lang/Enum;)Lhu/a;

    move-result-object v0

    sput-object v0, Lcom/roblox/protocols/calling/a$a;->e:Lhu/a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static final synthetic a()[Lcom/roblox/protocols/calling/a$a;
    .locals 3

    sget-object v0, Lcom/roblox/protocols/calling/a$a;->a:Lcom/roblox/protocols/calling/a$a;

    sget-object v1, Lcom/roblox/protocols/calling/a$a;->b:Lcom/roblox/protocols/calling/a$a;

    sget-object v2, Lcom/roblox/protocols/calling/a$a;->c:Lcom/roblox/protocols/calling/a$a;

    filled-new-array {v0, v1, v2}, [Lcom/roblox/protocols/calling/a$a;

    move-result-object v0

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/roblox/protocols/calling/a$a;
    .locals 1

    const-class v0, Lcom/roblox/protocols/calling/a$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/roblox/protocols/calling/a$a;

    return-object p0
.end method

.method public static values()[Lcom/roblox/protocols/calling/a$a;
    .locals 1

    sget-object v0, Lcom/roblox/protocols/calling/a$a;->d:[Lcom/roblox/protocols/calling/a$a;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/roblox/protocols/calling/a$a;

    return-object v0
.end method

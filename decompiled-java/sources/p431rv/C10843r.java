package p431rv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rv.r */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Lrv/r;", "Lrv/t$b;", "Lrv/n;", "connection", "<init>", "(Lrv/n;)V", BuildConfig.FLAVOR, "f", "()Ljava/lang/Void;", "g", "c", "()Lrv/n;", "d", "j", "a", "Lrv/n;", "i", BuildConfig.FLAVOR, "b", "Z", "()Z", "isReady", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10843r implements InterfaceC10845t.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C10839n connection;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean isReady;

    public C10843r(@NotNull C10839n connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.connection = connection;
        this.isReady = true;
    }

    @Override // p431rv.InterfaceC10845t.b
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getIsReady() {
        return this.isReady;
    }

    @Override // p431rv.InterfaceC10845t.b
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ InterfaceC10845t.b mo42549b() {
        return (InterfaceC10845t.b) m42701j();
    }

    @Override // p431rv.InterfaceC10845t.b
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public C10839n getConnection() {
        return this.connection;
    }

    @Override // p431rv.InterfaceC10845t.b, sv.InterfaceC11123d.a
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // p431rv.InterfaceC10845t.b
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC10845t.ConnectResult mo42552e() {
        return (InterfaceC10845t.ConnectResult) m42699g();
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public Void m42698f() {
        throw new IllegalStateException("already connected");
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public Void m42699g() {
        throw new IllegalStateException("already connected");
    }

    @Override // p431rv.InterfaceC10845t.b
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ InterfaceC10845t.ConnectResult mo42555h() {
        return (InterfaceC10845t.ConnectResult) m42698f();
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final C10839n m42700i() {
        return this.connection;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public Void m42701j() {
        throw new IllegalStateException("unexpected retry");
    }
}

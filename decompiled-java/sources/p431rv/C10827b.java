package p431rv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.net.Socket;
import org.jetbrains.annotations.NotNull;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4735k0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Ljava/net/Socket;", "Lrv/a;", "b", "(Ljava/net/Socket;)Lrv/a;", "Lew/k0;", "a", "(Lew/k0;)Lrv/a;", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10827b {

    /* JADX INFO: renamed from: rv.b$a */
    @Metadata(m29991d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\fR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"rv/b$a", "Lrv/a;", BuildConfig.FLAVOR, "cancel", "()V", "Lew/k0;", "a", "Lew/k0;", "delegate", "Lew/g;", "b", "Lew/g;", "()Lew/g;", Payload.SOURCE, "Lew/f;", "c", "Lew/f;", "()Lew/f;", "sink", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC10826a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC4735k0 delegate;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final InterfaceC4726g source;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC4724f sink;

        public a(InterfaceC4735k0 interfaceC4735k0) {
            this.delegate = interfaceC4735k0;
            this.source = C4751v.m22556c(interfaceC4735k0.getSource());
            this.sink = C4751v.m22555b(interfaceC4735k0.getSink());
        }

        @Override // p115ew.InterfaceC4735k0
        public void cancel() {
            this.delegate.cancel();
        }

        @Override // p115ew.InterfaceC4735k0
        /* JADX INFO: renamed from: a, reason: from getter */
        public InterfaceC4726g getSource() {
            return this.source;
        }

        @Override // p115ew.InterfaceC4735k0
        /* JADX INFO: renamed from: b, reason: from getter */
        public InterfaceC4724f getSink() {
            return this.sink;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC10826a m42541a(@NotNull InterfaceC4735k0 interfaceC4735k0) {
        Intrinsics.checkNotNullParameter(interfaceC4735k0, "<this>");
        return new a(interfaceC4735k0);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final InterfaceC10826a m42542b(@NotNull Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        return m42541a(C4751v.m22561h(socket));
    }
}

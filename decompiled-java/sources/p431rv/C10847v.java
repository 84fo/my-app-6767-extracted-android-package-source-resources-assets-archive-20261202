package p431rv;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rv.v */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lrv/v;", "Lrv/i;", "Lrv/t;", "routePlanner", "<init>", "(Lrv/t;)V", "Lrv/n;", "a", "()Lrv/n;", "Lrv/t;", "b", "()Lrv/t;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10847v implements InterfaceC10834i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10845t routePlanner;

    public C10847v(@NotNull InterfaceC10845t routePlanner) {
        Intrinsics.checkNotNullParameter(routePlanner, "routePlanner");
        this.routePlanner = routePlanner;
    }

    @Override // p431rv.InterfaceC10834i
    @NotNull
    /* JADX INFO: renamed from: a */
    public C10839n mo42602a() throws Throwable {
        IOException iOException = null;
        while (!getRoutePlanner().mo42694m()) {
            try {
                InterfaceC10845t.b bVarMo42686d = getRoutePlanner().mo42686d();
                if (!bVarMo42686d.getIsReady()) {
                    InterfaceC10845t.ConnectResult connectResultMo42555h = bVarMo42686d.mo42555h();
                    if (connectResultMo42555h.m42711f()) {
                        connectResultMo42555h = bVarMo42686d.getResult();
                    }
                    InterfaceC10845t.b nextPlan = connectResultMo42555h.getNextPlan();
                    Throwable throwable = connectResultMo42555h.getThrowable();
                    if (throwable != null) {
                        throw throwable;
                    }
                    if (nextPlan != null) {
                        getRoutePlanner().mo42685c().addFirst(nextPlan);
                    }
                }
                return bVarMo42686d.getConnection();
            } catch (IOException e10) {
                if (iOException == null) {
                    iOException = e10;
                } else {
                    C13927a.m52660a(iOException, e10);
                }
                if (!InterfaceC10845t.m42705b(getRoutePlanner(), null, 1, null)) {
                    throw iOException;
                }
            }
        }
        throw new IOException("Canceled");
    }

    @Override // p431rv.InterfaceC10834i
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public InterfaceC10845t getRoutePlanner() {
        return this.routePlanner;
    }
}

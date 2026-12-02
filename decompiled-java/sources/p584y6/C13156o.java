package p584y6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1049w0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: y6.o */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Ly6/o;", "Ly6/d;", "Lav/w0;", "Ly6/k;", "job", "<init>", "(Lav/w0;)V", BuildConfig.FLAVOR, "a", "()V", "Lav/w0;", "b", "()Lav/w0;", BuildConfig.FLAVOR, "c", "()Z", "isDisposed", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13156o implements InterfaceC13145d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1049w0<InterfaceC13152k> job;

    /* JADX WARN: Multi-variable type inference failed */
    public C13156o(@NotNull InterfaceC1049w0<? extends InterfaceC13152k> interfaceC1049w0) {
        this.job = interfaceC1049w0;
    }

    @Override // p584y6.InterfaceC13145d
    /* JADX INFO: renamed from: a */
    public void mo50231a() {
        if (m50348c()) {
            return;
        }
        InterfaceC0965d2.a.m5621a(mo50232b(), null, 1, null);
    }

    @Override // p584y6.InterfaceC13145d
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC1049w0<InterfaceC13152k> mo50232b() {
        return this.job;
    }

    /* JADX INFO: renamed from: c */
    public boolean m50348c() {
        return !mo50232b().mo5574b();
    }
}

package p552x6;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import mv.C8401h0;
import mv.InterfaceC8394e;
import mv.InterfaceC8396f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1012n;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: x6.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u00012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lx6/c;", "Lmv/f;", "Lkotlin/Function1;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lkotlinx/coroutines/CompletionHandler;", "Lmv/e;", "call", "Lav/n;", "Lmv/h0;", "continuation", "<init>", "(Lmv/e;Lav/n;)V", Payload.RESPONSE, "onResponse", "(Lmv/e;Lmv/h0;)V", "Ljava/io/IOException;", "Lokio/IOException;", "e", "onFailure", "(Lmv/e;Ljava/io/IOException;)V", "cause", "a", "(Ljava/lang/Throwable;)V", "Lmv/e;", "b", "Lav/n;", "coil-network-okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12794c implements InterfaceC8396f, Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8394e call;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1012n<C8401h0> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public C12794c(@NotNull InterfaceC8394e interfaceC8394e, @NotNull InterfaceC1012n<? super C8401h0> interfaceC1012n) {
        this.call = interfaceC8394e;
        this.continuation = interfaceC1012n;
    }

    /* JADX INFO: renamed from: a */
    public void m48675a(@Nullable Throwable cause) {
        try {
            this.call.cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // p638kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        m48675a(th2);
        return Unit.f28062a;
    }

    @Override // mv.InterfaceC8396f
    public void onFailure(@NotNull InterfaceC8394e call, @NotNull IOException e10) {
        if (call.getCanceled()) {
            return;
        }
        InterfaceC1012n<C8401h0> interfaceC1012n = this.continuation;
        C13946n.Companion companion = C13946n.INSTANCE;
        interfaceC1012n.resumeWith(C13946n.m52691b(C13947o.m52700a(e10)));
    }

    @Override // mv.InterfaceC8396f
    public void onResponse(@NotNull InterfaceC8394e call, @NotNull C8401h0 response) {
        this.continuation.resumeWith(C13946n.m52691b(response));
    }
}

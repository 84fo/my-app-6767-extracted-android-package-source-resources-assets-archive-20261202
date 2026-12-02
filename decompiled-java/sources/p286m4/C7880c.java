package p286m4;

import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C1063z2;
import p634zt.C13945m;
import p638kotlin.Metadata;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: m4.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m29992d2 = {"Lm4/b;", "a", "()Lm4/b;", "lifecycle-viewmodel"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C7880c {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C7879b m32353a() {
        CoroutineContext coroutineContextMo5873Y;
        try {
            coroutineContextMo5873Y = C0979g1.m5663c().mo5873Y();
        } catch (IllegalStateException unused) {
            coroutineContextMo5873Y = C7242e.f28124a;
        } catch (C13945m unused2) {
            coroutineContextMo5873Y = C7242e.f28124a;
        }
        return new C7879b(coroutineContextMo5873Y.plus(C1063z2.m5969b(null, 1, null)));
    }
}

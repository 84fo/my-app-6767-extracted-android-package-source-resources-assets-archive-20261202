package p445sw;

import android.annotation.TargetApi;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: sw.c */
/* JADX INFO: loaded from: classes2.dex */
public class C11135c {

    /* JADX INFO: renamed from: sw.c$a */
    @TargetApi(24)
    public static final class a extends C11135c {
        @Override // p445sw.C11135c
        /* JADX INFO: renamed from: a */
        public List<? extends InterfaceC11138e.a> mo43822a(Executor executor) {
            return Arrays.asList(new C11140g(), new C11142i(executor));
        }

        @Override // p445sw.C11135c
        /* JADX INFO: renamed from: b */
        public List<? extends InterfaceC11141h.a> mo43823b() {
            return Collections.singletonList(new C11151r());
        }
    }

    /* JADX INFO: renamed from: a */
    public List<? extends InterfaceC11138e.a> mo43822a(Executor executor) {
        return Collections.singletonList(new C11142i(executor));
    }

    /* JADX INFO: renamed from: b */
    public List<? extends InterfaceC11141h.a> mo43823b() {
        return Collections.EMPTY_LIST;
    }
}

package p144g0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p297n0.InterfaceC8501k1;
import p297n0.InterfaceC8511m1;

/* JADX INFO: renamed from: g0.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5514h0 {

    /* JADX INFO: renamed from: g0.h0$a */
    public static final class a implements InterfaceC8501k1 {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC8511m1> f21637a;

        public a(List<InterfaceC8511m1> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f21637a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // p297n0.InterfaceC8501k1
        /* JADX INFO: renamed from: a */
        public List<InterfaceC8511m1> mo25216a() {
            return this.f21637a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8501k1 m25214a(InterfaceC8511m1... interfaceC8511m1Arr) {
        return new a(Arrays.asList(interfaceC8511m1Arr));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8501k1 m25215b() {
        return m25214a(new InterfaceC8511m1.a());
    }
}

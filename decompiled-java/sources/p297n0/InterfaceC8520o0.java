package p297n0;

import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import p144g0.C5512g2;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p144g0.InterfaceC5561t;
import p144g0.InterfaceC5581y;
import p184i0.AbstractC6377b;
import p205j0.ResolvedFeatureGroup;
import p433s0.C10858f;

/* JADX INFO: renamed from: n0.o0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8520o0 extends InterfaceC5561t {
    /* JADX INFO: renamed from: A */
    default boolean m35008A(ResolvedFeatureGroup c6710b, C5512g2 c5512g2) {
        for (AbstractC6377b abstractC6377b : c6710b.m28530a()) {
            if (!abstractC6377b.mo27392d(this, c5512g2)) {
                C5555r1.m25289a("CameraInfoInternal", abstractC6377b + " is not supported.");
                return false;
            }
        }
        try {
            C8456c4.m34747c(this, c5512g2, false, c6710b);
            return true;
        } catch (IllegalArgumentException | C10858f.a e10) {
            C5555r1.m25290b("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    Set<Integer> mo34756a();

    /* JADX INFO: renamed from: c */
    Set<C5526k0> mo34757c();

    /* JADX INFO: renamed from: e */
    String mo6202e();

    /* JADX INFO: renamed from: f */
    void mo34758f(Executor executor, AbstractC8549u abstractC8549u);

    /* JADX INFO: renamed from: g */
    default void mo34759g(InterfaceC5581y interfaceC5581y) {
        C8456c4.m34746b(interfaceC5581y);
    }

    /* JADX INFO: renamed from: h */
    Rect mo34760h();

    /* JADX INFO: renamed from: j */
    List<Size> mo34761j(int i10);

    /* JADX INFO: renamed from: k */
    Object mo34762k();

    /* JADX INFO: renamed from: l */
    C8503k3 mo34763l();

    /* JADX INFO: renamed from: m */
    List<Size> mo34764m(int i10);

    /* JADX INFO: renamed from: n */
    default Set<Integer> mo34765n() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: o */
    boolean mo34766o();

    /* JADX INFO: renamed from: q */
    default InterfaceC8520o0 mo34767q() {
        return this;
    }

    /* JADX INFO: renamed from: r */
    List<Size> mo34768r(Range<Integer> range);

    /* JADX INFO: renamed from: s */
    boolean mo34769s();

    /* JADX INFO: renamed from: t */
    EnumC8444a4 mo34770t();

    /* JADX INFO: renamed from: v */
    void mo34771v(AbstractC8549u abstractC8549u);

    /* JADX INFO: renamed from: x */
    InterfaceC8576z1 mo34772x();

    /* JADX INFO: renamed from: y */
    List<Size> mo34773y();
}

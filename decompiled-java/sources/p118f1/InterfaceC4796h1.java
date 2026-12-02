package p118f1;

import android.util.Size;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p144g0.C5526k0;
import p160h1.AbstractC6082i;

/* JADX INFO: renamed from: f1.h1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4796h1 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4796h1 f19201a = new a();

    /* JADX INFO: renamed from: f1.h1$a */
    public class a implements InterfaceC4796h1 {
        @Override // p118f1.InterfaceC4796h1
        /* JADX INFO: renamed from: c */
        public Set<C5526k0> mo22676c() {
            return new HashSet();
        }

        @Override // p118f1.InterfaceC4796h1
        /* JADX INFO: renamed from: e */
        public List<C4842x> mo22678e(C5526k0 c5526k0) {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: a */
    default C4842x mo22674a(Size size, C5526k0 c5526k0) {
        return C4842x.f19465g;
    }

    /* JADX INFO: renamed from: b */
    default AbstractC6082i mo22675b(Size size, C5526k0 c5526k0) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    Set<C5526k0> mo22676c();

    /* JADX INFO: renamed from: d */
    default AbstractC6082i mo22677d(C4842x c4842x, C5526k0 c5526k0) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    List<C4842x> mo22678e(C5526k0 c5526k0);
}

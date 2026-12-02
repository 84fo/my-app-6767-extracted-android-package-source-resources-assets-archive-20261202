package pn;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import p313nn.AbstractC8798i0;
import p313nn.C8800j0;
import p313nn.C8804m;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: pn.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\"\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00008BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m29992d2 = {"Landroid/view/View;", BuildConfig.FLAVOR, "b", "(Landroid/view/View;)Ljava/lang/String;", "getNamedKey$annotations", "(Landroid/view/View;)V", "namedKey", "wf1-container-android"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C10088f {
    /* JADX INFO: renamed from: b */
    public static final String m40252b(View view) {
        AbstractC8798i0<?> abstractC8798i0M36182d = C8800j0.m36182d(view);
        Object objMo36169c = abstractC8798i0M36182d == null ? null : abstractC8798i0M36182d.mo36169c();
        C8804m c8804m = objMo36169c == null ? null : (C8804m) objMo36169c;
        String compatibilityKey = c8804m != null ? c8804m.getCompatibilityKey() : null;
        if (compatibilityKey != null) {
            return compatibilityKey;
        }
        throw new IllegalStateException(("Expected " + view + " to be showing a " + ((Object) C8804m.class.getSimpleName()) + "<*> rendering, found " + c8804m).toString());
    }
}

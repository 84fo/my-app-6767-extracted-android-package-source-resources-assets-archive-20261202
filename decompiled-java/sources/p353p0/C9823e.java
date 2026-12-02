package p353p0;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: renamed from: p0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9823e implements Comparator<Size> {

    /* JADX INFO: renamed from: a */
    public boolean f36973a;

    public C9823e() {
        this(false);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Size size, Size size2) {
        int iSignum = Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        return this.f36973a ? iSignum * (-1) : iSignum;
    }

    public C9823e(boolean z10) {
        this.f36973a = z10;
    }
}

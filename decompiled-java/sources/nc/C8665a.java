package nc;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.C0370d1;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import p245kc.C7098a;

/* JADX INFO: renamed from: nc.a */
/* JADX INFO: loaded from: classes2.dex */
public class C8665a extends C0370d1.b {

    /* JADX INFO: renamed from: c */
    public final View f33098c;

    /* JADX INFO: renamed from: d */
    public int f33099d;

    /* JADX INFO: renamed from: e */
    public int f33100e;

    /* JADX INFO: renamed from: f */
    public final int[] f33101f;

    public C8665a(View view) {
        super(0);
        this.f33101f = new int[2];
        this.f33098c = view;
    }

    @Override // androidx.core.view.C0370d1.b
    /* JADX INFO: renamed from: b */
    public void mo2097b(@NonNull C0370d1 c0370d1) {
        this.f33098c.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.C0370d1.b
    /* JADX INFO: renamed from: c */
    public void mo2098c(@NonNull C0370d1 c0370d1) {
        this.f33098c.getLocationOnScreen(this.f33101f);
        this.f33099d = this.f33101f[1];
    }

    @Override // androidx.core.view.C0370d1.b
    @NonNull
    /* JADX INFO: renamed from: d */
    public WindowInsetsCompat mo2099d(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<C0370d1> list) {
        for (C0370d1 c0370d1 : list) {
            if ((c0370d1.m2090d() & WindowInsetsCompat.Type.ime()) != 0) {
                this.f33098c.setTranslationY(C7098a.m29607c(this.f33100e, 0, c0370d1.m2089c()));
                break;
            }
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.C0370d1.b
    @NonNull
    /* JADX INFO: renamed from: e */
    public C0370d1.a mo2100e(@NonNull C0370d1 c0370d1, @NonNull C0370d1.a aVar) {
        this.f33098c.getLocationOnScreen(this.f33101f);
        int i10 = this.f33099d - this.f33101f[1];
        this.f33100e = i10;
        this.f33098c.setTranslationY(i10);
        return aVar;
    }
}

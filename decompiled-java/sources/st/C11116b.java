package st;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: st.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11116b {

    /* JADX INFO: renamed from: a */
    public final float f41178a;

    public C11116b(float f10) {
        this.f41178a = f10;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11116b m43754a(@NonNull Context context) {
        return new C11116b(context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: b */
    public int m43755b(int i10) {
        return (int) ((i10 * this.f41178a) + 0.5f);
    }
}

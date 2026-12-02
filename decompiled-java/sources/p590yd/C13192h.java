package p590yd;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import p457tb.C11292k;
import p457tb.C11296m;

/* JADX INFO: renamed from: yd.h */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
public final class C13192h implements InterfaceC13187c {

    /* JADX INFO: renamed from: a */
    public final C13197m f48354a;

    /* JADX INFO: renamed from: b */
    public final Handler f48355b = new Handler(Looper.getMainLooper());

    public C13192h(C13197m c13197m) {
        this.f48354a = c13197m;
    }

    @Override // p590yd.InterfaceC13187c
    @NonNull
    /* JADX INFO: renamed from: a */
    public final Task<AbstractC13186b> mo50388a() {
        return this.f48354a.m50395a();
    }

    @Override // p590yd.InterfaceC13187c
    @NonNull
    /* JADX INFO: renamed from: b */
    public final Task<Void> mo50389b(@NonNull Activity activity, @NonNull AbstractC13186b abstractC13186b) {
        if (abstractC13186b.zzb()) {
            return C11296m.m44272f(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", abstractC13186b.mo50387a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        C11292k c11292k = new C11292k();
        intent.putExtra("result_receiver", new ResultReceiverC13191g(this, this.f48355b, c11292k));
        activity.startActivity(intent);
        return c11292k.m44262a();
    }
}

package p291m9;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.y */
/* JADX INFO: loaded from: classes.dex */
public final class C7978y implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11292k f30041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7981z f30042b;

    public C7978y(C7981z c7981z, C11292k c11292k) {
        this.f30042b = c7981z;
        this.f30041a = c11292k;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NonNull Task task) {
        this.f30042b.f30048b.remove(this.f30041a);
    }
}

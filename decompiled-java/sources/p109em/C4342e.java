package p109em;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import p029b9.C1142a;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;

/* JADX INFO: renamed from: em.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4342e {

    /* JADX INFO: renamed from: em.e$a */
    public class a implements InterfaceC11284g<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f17814a;

        public a(String str) {
            this.f17814a = str;
        }

        @Override // p457tb.InterfaceC11284g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            Log.i(this.f17814a, "onSuccess.");
        }
    }

    /* JADX INFO: renamed from: em.e$b */
    public class b implements InterfaceC11282f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f17816a;

        public b(String str) {
            this.f17816a = str;
        }

        @Override // p457tb.InterfaceC11282f
        public void onFailure(@NonNull Exception exc) {
            Log.i(this.f17816a, "onFailure.");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21281a(Context context, String str) {
        Task<Void> taskMo443P = C1142a.m6420a(context).mo443P();
        taskMo443P.mo12263g(new a(str));
        taskMo443P.mo12261e(new b(str));
    }
}

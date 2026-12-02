package lt;

import android.content.Context;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import mt.C8381a;

/* JADX INFO: renamed from: lt.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7694e {

    /* JADX INFO: renamed from: lt.e$a */
    public interface a {
        @NonNull
        /* JADX INFO: renamed from: a */
        a mo31785a(@NonNull InterfaceC7699j interfaceC7699j);

        @NonNull
        AbstractC7694e build();
    }

    /* JADX INFO: renamed from: lt.e$b */
    public interface b {
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m31780a(@NonNull Context context) {
        return new C7695f(context).mo31785a(C8381a.m34090r());
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static AbstractC7694e m31781b(@NonNull Context context) {
        return m31780a(context).mo31785a(C8381a.m34090r()).build();
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo31782c(@NonNull TextView textView, @NonNull String str);

    /* JADX INFO: renamed from: d */
    public abstract void mo31783d(@NonNull TextView textView, @NonNull Spanned spanned);

    @NonNull
    /* JADX INFO: renamed from: e */
    public abstract Spanned mo31784e(@NonNull String str);
}

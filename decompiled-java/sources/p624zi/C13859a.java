package p624zi;

import android.content.Context;
import android.content.res.Resources;
import com.github.luben.zstd.BuildConfig;
import java.util.IllegalFormatException;
import p340ok.C9721q;

/* JADX INFO: renamed from: zi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C13859a {
    /* JADX INFO: renamed from: a */
    public static String m52457a() {
        C9721q.m38945e("rbx.strings", "context is null");
        return BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: b */
    public static String m52458b(Context context, int i10, Object... objArr) {
        try {
            C9721q.m38949i("rbx.strings", "ResourceId: " + i10);
            return objArr.length > 0 ? context.getString(i10, objArr) : context.getString(i10);
        } catch (Resources.NotFoundException unused) {
            C9721q.m38944d("Resources.NotFoundException thrown in getStringFromResources()");
            return BuildConfig.FLAVOR;
        } catch (IllegalFormatException unused2) {
            C9721q.m38944d("IllegalFormatException thrown in getStringFromResources()");
            return BuildConfig.FLAVOR;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m52459c(Context context, int i10, Object... objArr) {
        return context == null ? m52457a() : m52458b(context, i10, objArr);
    }
}

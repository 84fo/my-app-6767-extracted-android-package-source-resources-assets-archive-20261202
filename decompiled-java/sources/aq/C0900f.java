package aq;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p143g.InterfaceC5475b;
import p158h.AbstractC6062a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aq.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Laq/h0;", "Laq/b;", BuildConfig.FLAVOR, "b", "()Laq/h0;", "launchers_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0900f {

    /* JADX INFO: renamed from: aq.f$a */
    @Metadata(m29991d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"aq/f$a", "Lh/a;", "Laq/b;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Laq/b;)Landroid/content/Intent;", "resultCode", "intent", "b", "(ILandroid/content/Intent;)Ljava/lang/Integer;", "launchers_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends AbstractC6062a<InterfaceC0892b, Integer> {
        @Override // p158h.AbstractC6062a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Intent createIntent(Context context, InterfaceC0892b input) {
            Intent intent;
            Intent intent2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(input, "input");
            if (input instanceof C0894c) {
                C0894c c0894c = (C0894c) input;
                intent = c0894c.getIntent().f45548a;
                intent.setData(Uri.parse(c0894c.getUrl()));
            } else {
                if (!(input instanceof C0890a)) {
                    throw new C13944l();
                }
                C0890a c0890a = (C0890a) input;
                intent = c0890a.getIntent().f43871a;
                intent.setData(Uri.parse(c0890a.getUrl()));
                intent.putExtra("androidx.browser.auth.extra.HTTPS_REDIRECT_HOST", c0890a.getHost());
                intent.putExtra("androidx.browser.auth.extra.HTTPS_REDIRECT_PATH", c0890a.getPath());
            }
            Intrinsics.checkNotNull(intent);
            String packageName = input.getPackageName();
            return (packageName == null || (intent2 = intent.setPackage(packageName)) == null) ? intent : intent2;
        }

        @Override // p158h.AbstractC6062a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer parseResult(int resultCode, Intent intent) {
            return Integer.valueOf(resultCode);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C0905h0<InterfaceC0892b, Integer> m5373b() {
        return new C0905h0<>(new a(), new InterfaceC5475b() { // from class: aq.e
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                C0900f.m5374c(((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static final void m5374c(int i10) {
        new C0904h().m5384b(i10);
    }
}

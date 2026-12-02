package p124f7;

import com.github.luben.zstd.BuildConfig;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p638kotlin.Metadata;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: f7.l */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0018\u0010\u000e\u001a\u00020\u000b*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lew/k;", "Lew/b0;", "file", BuildConfig.FLAVOR, "mustCreate", BuildConfig.FLAVOR, "a", "(Lew/k;Lew/b0;Z)V", "directory", "c", "(Lew/k;Lew/b0;)V", BuildConfig.FLAVOR, "d", "(Lew/b0;)Ljava/lang/String;", "extension", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4963l {
    /* JADX INFO: renamed from: a */
    public static final void m23771a(@NotNull AbstractC4734k abstractC4734k, @NotNull C4717b0 c4717b0, boolean z10) {
        if (z10) {
            C4958h0.m23743h(abstractC4734k.mo22518u(c4717b0, true));
        } else {
            if (abstractC4734k.m22512m(c4717b0)) {
                return;
            }
            C4958h0.m23743h(abstractC4734k.m22517s(c4717b0));
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m23772b(AbstractC4734k abstractC4734k, C4717b0 c4717b0, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        m23771a(abstractC4734k, c4717b0, z10);
    }

    /* JADX INFO: renamed from: c */
    public static final void m23773c(@NotNull AbstractC4734k abstractC4734k, @NotNull C4717b0 c4717b0) throws IOException {
        try {
            IOException iOException = null;
            for (C4717b0 c4717b1 : abstractC4734k.mo22513n(c4717b0)) {
                try {
                    if (abstractC4734k.m22514o(c4717b1).getIsDirectory()) {
                        m23773c(abstractC4734k, c4717b1);
                    }
                    abstractC4734k.m22510h(c4717b1);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final String m23774d(@NotNull C4717b0 c4717b0) {
        return StringsKt.m30483a1(c4717b0.m22311e(), '.', BuildConfig.FLAVOR);
    }
}

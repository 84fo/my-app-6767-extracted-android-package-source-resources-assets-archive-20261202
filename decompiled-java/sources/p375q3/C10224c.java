package p375q3;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;

/* JADX INFO: renamed from: q3.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R$\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u000b"}, m29992d2 = {"Lq3/c;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "Ljava/util/ArrayList;", "Lq3/b;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "listeners", "customview-poolingcontainer_release"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C10224c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<InterfaceC10223b> listeners = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m40974a() {
        for (int iM30217m = C7220p.m30217m(this.listeners); -1 < iM30217m; iM30217m--) {
            this.listeners.get(iM30217m).m40973a();
        }
    }
}

package kr;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import p472u7.C11671b;
import p472u7.C11672c;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: kr.w */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Lkr/w;", "Lu7/c;", BuildConfig.FLAVOR, "Lu7/b;", "frameInfo", "d", "(Lu7/b;)Ljava/lang/Integer;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7371w extends C11672c<Integer> {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ThemeableLottieAnimationView f28437d;

    public C7371w(ThemeableLottieAnimationView themeableLottieAnimationView) {
        this.f28437d = themeableLottieAnimationView;
    }

    @Override // p472u7.C11672c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Integer mo9159a(C11671b<Integer> frameInfo) {
        Integer num = (Integer) this.f28437d.srcColorToDestColor.get(frameInfo != null ? frameInfo.m45246g() : null);
        if (num != null) {
            return num;
        }
        if (frameInfo != null) {
            return frameInfo.m45241b();
        }
        return null;
    }
}

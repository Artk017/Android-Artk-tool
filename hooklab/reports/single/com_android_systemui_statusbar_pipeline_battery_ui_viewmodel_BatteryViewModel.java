package com.android.systemui.statusbar.pipeline.battery.ui.viewmodel;

import android.content.Context;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryAttributionModel;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryGlyph;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.Glyph;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BatteryViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(BatteryViewModel.class, "level", "getLevel()Ljava/lang/Integer;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, BatteryViewModel.class, "isFull", "isFull()Z", 0), new PropertyReference1Impl(BatteryViewModel.class, "isCharging", "isCharging()Z", 0), new PropertyReference1Impl(BatteryViewModel.class, "glyphList", "getGlyphList()Ljava/util/List;", 0), new PropertyReference1Impl(BatteryViewModel.class, "attribution", "getAttribution()Lcom/android/systemui/statusbar/pipeline/battery/shared/ui/BatteryGlyph;", 0), new PropertyReference1Impl(BatteryViewModel.class, "colorProfile", "getColorProfile()Lcom/android/systemui/statusbar/pipeline/battery/ui/viewmodel/ColorProfile;", 0), new PropertyReference1Impl(BatteryViewModel.class, "contentDescription", "getContentDescription()Lcom/android/systemui/common/shared/model/ContentDescription;", 0)};
    public static final Companion Companion = new Companion();
    public static final String TEST_TAG = "battery";
    private final Flow _colorProfile;
    private final Flow _glyphList;
    private final ReadOnlyProperty attribution$delegate;
    private final Flow attributionGlyph;
    private final State batteryTimeRemainingEstimate$delegate;
    private final ReadOnlyProperty colorProfile$delegate;
    private final ReadOnlyProperty contentDescription$delegate;
    private final ReadOnlyProperty glyphList$delegate;
    private final BatteryInteractor interactor;
    private final ReadOnlyProperty isCharging$delegate;
    private final ReadOnlyProperty isFull$delegate;
    private final ReadOnlyProperty level$delegate;
    private final Flow levelGlyphs;

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class AlwaysShowPercent extends BatteryViewModel {

        /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
        public interface Factory extends Factory {
            @Override // com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.Factory
            AlwaysShowPercent create();

            @Override // com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.Factory
            /* synthetic */ BatteryViewModel create();
        }

        public AlwaysShowPercent(BatteryInteractor batteryInteractor, Context context) {
            super(batteryInteractor, FlowKt.flowOf(Boolean.TRUE), context);
        }
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class BasedOnUserSetting extends BatteryViewModel {

        /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
        public interface Factory extends Factory {
            @Override // com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.Factory
            BasedOnUserSetting create();

            @Override // com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.Factory
            /* synthetic */ BatteryViewModel create();
        }

        public BasedOnUserSetting(BatteryInteractor batteryInteractor, Context context) {
            super(batteryInteractor, batteryInteractor.isBatteryPercentSettingEnabled(), context);
        }
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    /* JADX INFO: loaded from: classes7.dex */
    public final class Companion {
        /* JADX INFO: renamed from: getStatusBarBatteryHeight-kPz2Gy4, reason: not valid java name */
        public final long m6791getStatusBarBatteryHeightkPz2Gy4(Context context) {
            return TextUnitKt.pack(context.getResources().getFloat(R.dimen.status_bar_icon_scale_factor) * 13.0f, 4294967296L);
        }

        public final TextStyle getStatusBarBatteryTextStyle(Context context, Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(178524804, i, -1, "com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.Companion.getStatusBarBatteryTextStyle (BatteryViewModel.kt:262)");
            }
            TextStyle bodyMediumEmphasized = MaterialTheme.INSTANCE.getTypography(composer, 0).getBodyMediumEmphasized();
            long jM4236getFontSizeXSAIIZE = bodyMediumEmphasized.m4236getFontSizeXSAIIZE();
            float f = context.getResources().getFloat(R.dimen.status_bar_icon_scale_factor);
            TextUnitKt.m4590checkArithmeticR2X_6o(jM4236getFontSizeXSAIIZE);
            TextStyle textStyleM4232copyp1EtxEg = bodyMediumEmphasized.m4232copyp1EtxEg((16777213 & 1) != 0 ? bodyMediumEmphasized.spanStyle.m4189getColor0d7_KjU() : 0L, (16777213 & 2) != 0 ? bodyMediumEmphasized.spanStyle.m4190getFontSizeXSAIIZE() : TextUnitKt.pack(TextUnit.m4585getValueimpl(jM4236getFontSizeXSAIIZE) * f, 1095216660480L & jM4236getFontSizeXSAIIZE), (16777213 & 4) != 0 ? bodyMediumEmphasized.spanStyle.getFontWeight() : null, bodyMediumEmphasized.spanStyle.m4191getFontStyle4Lr2A7w(), bodyMediumEmphasized.spanStyle.m4192getFontSynthesisZQGJjVo(), (16777213 & 32) != 0 ? bodyMediumEmphasized.spanStyle.getFontFamily() : null, bodyMediumEmphasized.spanStyle.getFontFeatureSettings(), (16777213 & 128) != 0 ? bodyMediumEmphasized.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, bodyMediumEmphasized.spanStyle.m4188getBaselineShift5SSeXJ0(), bodyMediumEmphasized.spanStyle.getTextGeometricTransform(), bodyMediumEmphasized.spanStyle.getLocaleList(), bodyMediumEmphasized.spanStyle.m4187getBackground0d7_KjU(), bodyMediumEmphasized.spanStyle.getTextDecoration(), bodyMediumEmphasized.spanStyle.getShadow(), bodyMediumEmphasized.spanStyle.getDrawStyle(), (16777213 & 32768) != 0 ? bodyMediumEmphasized.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16777213 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? bodyMediumEmphasized.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16777213 & 131072) != 0 ? bodyMediumEmphasized.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, bodyMediumEmphasized.paragraphStyle.getTextIndent(), (16777213 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? bodyMediumEmphasized.platformStyle : null, (16777213 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? bodyMediumEmphasized.paragraphStyle.getLineHeightStyle() : null, (16777213 & 2097152) != 0 ? bodyMediumEmphasized.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16777213 & 4194304) != 0 ? bodyMediumEmphasized.paragraphStyle.m4156getHyphensvmbZdU8() : 0, bodyMediumEmphasized.paragraphStyle.getTextMotion());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return textStyleM4232copyp1EtxEg;
        }

        public final List<BatteryGlyph> glyphRepresentation(int i) {
            Glyph glyph;
            String strValueOf = String.valueOf(i);
            ArrayList arrayList = new ArrayList(strValueOf.length());
            for (int i2 = 0; i2 < strValueOf.length(); i2++) {
                char cCharAt = strValueOf.charAt(i2);
                BatteryViewModel.Companion.getClass();
                switch (cCharAt) {
                    case '0':
                        glyph = BatteryGlyph.Zero.INSTANCE;
                        break;
                    case '1':
                        glyph = BatteryGlyph.One.INSTANCE;
                        break;
                    case '2':
                        glyph = BatteryGlyph.Two.INSTANCE;
                        break;
                    case '3':
                        glyph = BatteryGlyph.Three.INSTANCE;
                        break;
                    case '4':
                        glyph = BatteryGlyph.Four.INSTANCE;
                        break;
                    case '5':
                        glyph = BatteryGlyph.Five.INSTANCE;
                        break;
                    case '6':
                        glyph = BatteryGlyph.Six.INSTANCE;
                        break;
                    case '7':
                        glyph = BatteryGlyph.Seven.INSTANCE;
                        break;
                    case '8':
                        glyph = BatteryGlyph.Eight.INSTANCE;
                        break;
                    case '9':
                        glyph = BatteryGlyph.Nine.INSTANCE;
                        break;
                    default:
                        throw new IllegalArgumentException("cannot make glyph from char (" + cCharAt + ")");
                }
                arrayList.add(glyph);
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public interface Factory {
        BatteryViewModel create();
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class ShowPercentWhenChargingOrSetting extends BatteryViewModel {

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel$ShowPercentWhenChargingOrSetting$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
        /* JADX INFO: loaded from: classes7.dex */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            /* synthetic */ boolean Z$0;
            /* synthetic */ boolean Z$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
                anonymousClass1.Z$0 = zBooleanValue;
                anonymousClass1.Z$1 = zBooleanValue2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                boolean z2 = this.Z$1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(z || z2);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
        public interface Factory extends Factory {
            @Override // com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.Factory
            ShowPercentWhenChargingOrSetting create();

            @Override // com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.Factory
            /* synthetic */ BatteryViewModel create();
        }

        public ShowPercentWhenChargingOrSetting(BatteryInteractor batteryInteractor, Context context) {
            super(batteryInteractor, FlowKt.combine(batteryInteractor.isCharging(), batteryInteractor.isBatteryPercentSettingEnabled(), new AnonymousClass1(3, null)), context);
        }
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    /* JADX INFO: loaded from: classes7.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BatteryAttributionModel.values().length];
            try {
                BatteryAttributionModel batteryAttributionModel = BatteryAttributionModel.Defend;
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel2 = BatteryAttributionModel.Defend;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel3 = BatteryAttributionModel.Defend;
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel4 = BatteryAttributionModel.Defend;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BatteryViewModel(BatteryInteractor batteryInteractor, Flow flow, Context context) {
        super(3, null, false);
        this.interactor = batteryInteractor;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(batteryInteractor.getLevel(), 0);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.level$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        Flow flowIsFull = batteryInteractor.isFull();
        Boolean bool = Boolean.FALSE;
        this.isFull$delegate = hydratedStateOf(flowIsFull, bool).provideDelegate(this, kPropertyArr[1]);
        this.isCharging$delegate = hydratedStateOf(batteryInteractor.isCharging(), bool).provideDelegate(this, kPropertyArr[2]);
        Flow level = batteryInteractor.getLevel();
        BatteryViewModel$special$$inlined$map$1 batteryViewModel$special$$inlined$map$1 = new BatteryViewModel$special$$inlined$map$1(null == true ? 1 : 0);
        batteryViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = level;
        VarHandle.storeStoreFence();
        this.levelGlyphs = batteryViewModel$special$$inlined$map$1;
        Flow flowTransformLatest = FlowKt.transformLatest(flow, new BatteryViewModel$special$$inlined$flatMapLatest$1(null, this));
        this._glyphList = flowTransformLatest;
        this.glyphList$delegate = hydratedStateOf(flowTransformLatest, CollectionsKt__CollectionsKt.emptyList()).provideDelegate(this, kPropertyArr[3]);
        Flow batteryAttributionType = batteryInteractor.getBatteryAttributionType();
        BatteryViewModel$special$$inlined$map$1 batteryViewModel$special$$inlined$map$2 = new BatteryViewModel$special$$inlined$map$1(1);
        batteryViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = batteryAttributionType;
        VarHandle.storeStoreFence();
        this.attributionGlyph = batteryViewModel$special$$inlined$map$2;
        this.attribution$delegate = hydratedStateOf(batteryViewModel$special$$inlined$map$2, (Object) null).provideDelegate(this, kPropertyArr[4]);
        Flow flowCombine = FlowKt.combine(batteryInteractor.getBatteryAttributionType(), batteryInteractor.isCritical(), new BatteryViewModel$_colorProfile$1(3, null));
        this._colorProfile = flowCombine;
        this.colorProfile$delegate = hydratedStateOf(flowCombine, new ColorProfile(BatteryColors.DarkTheme.Default.INSTANCE, BatteryColors.LightTheme.Default.INSTANCE)).provideDelegate(this, kPropertyArr[5]);
        this.contentDescription$delegate = hydratedStateOf(FlowKt.combine(batteryInteractor.getBatteryAttributionType(), batteryInteractor.getLevel(), new BatteryViewModel$contentDescription$2(context, null)), new ContentDescription.Loaded(null)).provideDelegate(this, kPropertyArr[6]);
        this.batteryTimeRemainingEstimate$delegate = hydratedStateOf(FlowKt.transformLatest(batteryInteractor.isCharging(), new BatteryViewModel$special$$inlined$flatMapLatest$2(null, this)), "timeRemainingEstimate", null);
    }

    public final BatteryGlyph getAttribution() {
        return (BatteryGlyph) this.attribution$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final Flow getAttributionGlyph() {
        return this.attributionGlyph;
    }

    public final String getBatteryTimeRemainingEstimate() {
        return (String) this.batteryTimeRemainingEstimate$delegate.getValue();
    }

    public final ColorProfile getColorProfile() {
        return (ColorProfile) this.colorProfile$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final ContentDescription getContentDescription() {
        return (ContentDescription) this.contentDescription$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public List<BatteryGlyph> getGlyphList() {
        return (List) this.glyphList$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final BatteryInteractor getInteractor() {
        return this.interactor;
    }

    public final Integer getLevel() {
        return (Integer) this.level$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean isFull() {
        return ((Boolean) this.isFull$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }
}

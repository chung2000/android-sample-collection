# android-sample-collection

흩어져 있던 안드로이드 샘플/학습용 프로젝트들을 하나의 모노레포로 모은 저장소입니다.
각 프로젝트는 **독립 빌드 가능**하도록 자체 Gradle wrapper와 설정을 그대로 유지합니다.
원본 저장소의 빌드 산출물(`build/`, `.gradle/`, IDE 설정 등)은 정리하여 제거했습니다.

> 원본: [github.com/chung2000](https://github.com/chung2000) 의 개별 저장소 17개 (커밋 히스토리 미보존, 스냅샷 통합)

## 디렉터리 구조

| 카테고리 | 설명 |
|----------|------|
| [`ui/`](ui/) | UI 컴포넌트 / 위젯 / 애니메이션 샘플 |
| [`media/`](media/) | 오디오 녹음·재생 등 미디어 샘플 |
| [`network/`](network/) | 네트워크 통신 샘플 |
| [`webview/`](webview/) | WebView / JS Bridge 샘플 |
| [`architecture/`](architecture/) | 아키텍처 / 라이브러리 패턴 샘플 |
| [`system/`](system/) | 시스템 정보·상태 연동 샘플 |
| [`build-gradle/`](build-gradle/) | Gradle 빌드 / 플러그인 실험 |
| [`template/`](template/) | 빈 프로젝트 / 모듈 템플릿 |

## 프로젝트 목록 (17개)

### ui/ — UI 컴포넌트
| 프로젝트 | 언어 | 설명 |
|----------|------|------|
| [My-FAB-Application](ui/My-FAB-Application) | Java | Floating Action Button 샘플 |
| [MyCardViewApplication](ui/MyCardViewApplication) | Java | CardView 레이아웃 샘플 |
| [MyNavigationDrawerApplication](ui/MyNavigationDrawerApplication) | Kotlin | Navigation Drawer 샘플 |
| [MyViewSlideDownApplication](ui/MyViewSlideDownApplication) | Java | View 슬라이드 다운 애니메이션 샘플 |

### media/ — 미디어
| 프로젝트 | 언어 | 설명 |
|----------|------|------|
| [AudioTrackMp3Player](media/AudioTrackMp3Player) | Java | AudioTrack 기반 MP3 플레이어 (PCM 재생) |
| [My-AudioRecord-Application](media/My-AudioRecord-Application) | Java | 오디오 녹음(AudioRecord) 샘플 |

### network/ — 네트워크
| 프로젝트 | 언어 | 설명 |
|----------|------|------|
| [MyRetrofitApplication](network/MyRetrofitApplication) | Java | Retrofit REST 통신 예제 |

### webview/ — WebView
| 프로젝트 | 언어 | 설명 |
|----------|------|------|
| [My-WebViewBridge-Application](webview/My-WebViewBridge-Application) | Java/Kotlin | WebView ↔ JS Bridge 통신 샘플 |

### architecture/ — 아키텍처
| 프로젝트 | 언어 | 설명 |
|----------|------|------|
| [eventbusapp](architecture/eventbusapp) | Kotlin | EventBus 패턴 테스트 앱 |

### system/ — 시스템
| 프로젝트 | 언어 | 설명 |
|----------|------|------|
| [BatteryStatusApp](system/BatteryStatusApp) | Java | 배터리 상태 모니터링 샘플 |

### build-gradle/ — 빌드/플러그인
| 프로젝트 | 언어 | 설명 |
|----------|------|------|
| [MyGradleBuildApplication](build-gradle/MyGradleBuildApplication) | Java | Gradle 빌드 설정 실험 |
| [MyGradleTestApplication](build-gradle/MyGradleTestApplication) | Kotlin | Gradle 테스트 설정 실험 |
| [groovy-android-gradle-plugin-master](build-gradle/groovy-android-gradle-plugin-master) | Groovy | Android용 Groovy 언어 지원 Gradle 플러그인 (deprecated, 참고용) |

### template/ — 템플릿
| 프로젝트 | 언어 | 설명 |
|----------|------|------|
| [My-Empty-Application](template/My-Empty-Application) | Kotlin | 빈 Kotlin 프로젝트 템플릿 |
| [MyIntelliJApplication](template/MyIntelliJApplication) | Kotlin | IntelliJ 기반 Kotlin 템플릿 |
| [My-IntelliJava-Application](template/My-IntelliJava-Application) | Java | IntelliJ 기반 Java 템플릿 |
| [MyLibraryApplication](template/MyLibraryApplication) | Java | Android Library 모듈 구성 샘플 |

## 빌드 방법

각 프로젝트는 독립적으로 빌드합니다. 해당 디렉터리에서 자체 Gradle wrapper를 사용하세요.

```bash
cd ui/My-FAB-Application
./gradlew assembleDebug
```

> 프로젝트마다 사용하는 AGP/Gradle 버전이 다를 수 있으며, 일부 오래된 샘플은 최신 Android Studio에서 마이그레이션이 필요할 수 있습니다.

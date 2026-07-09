package com.team08.backend.domain.chapter.controller;

import com.team08.backend.domain.chapter.dto.ChapterCreateRequest;
import com.team08.backend.domain.chapter.dto.ChapterWithLecturesResponse;
import com.team08.backend.domain.lecture.dto.LectureEnterResponse;
import com.team08.backend.domain.chapter.service.ChapterService;
import jakarta.validation.Valid;
import com.team08.backend.global.auth.principal.LoginUserPrincipal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "챕터", description = "챕터 조회 및 강의 입장 API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/courses/{courseId}")
public class ChapterController {

    private final ChapterService chapterService;
    @Operation(
            summary = "챕터 생성"
    )
    @PostMapping("/chapters")
    @ResponseStatus(HttpStatus.CREATED)
    public Long createChapter(
            @PathVariable Long courseId,
            @AuthenticationPrincipal LoginUserPrincipal principal,
            @Valid @RequestBody ChapterCreateRequest request) {

        return chapterService.createChapter(courseId, principal.user().id(), request);
    }

    @Operation(
            summary = "챕터 리스트 조회",
            description = "코스에 속한 챕터 목록을 강의 목록과 함께 순서대로 조회합니다."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "조회 성공")
    })
    @GetMapping("/chapters")
    public List<ChapterWithLecturesResponse> getChapters(
            @Parameter(description = "코스 ID")
            @Positive(message = "코스 ID는 1 이상의 양수여야 합니다.")
            @PathVariable Long courseId) {
        return chapterService.getChaptersWithLectures(courseId);
    }

    @Operation(
            summary = "강좌 내 최근 수강 강의 조회",
            description = "해당 강좌에서 사용자가 가장 최근에 수강한 강의를 반환합니다. 수강 이력이 없으면 null을 반환합니다."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "조회 성공 (수강 이력 없으면 null)")
    })
    @GetMapping("/lectures/last-watched")
    public LectureEnterResponse getLastWatchedLecture(
            @Parameter(description = "강좌 ID")
            @Positive(message = "코스 ID는 1 이상의 양수여야 합니다.")
            @PathVariable Long courseId,
            @AuthenticationPrincipal LoginUserPrincipal principal) {
        return chapterService.getLastWatchedLecture(courseId, principal.user().id());
    }
//
//    @Operation(
//            summary = "챕터 첫 강의 입장",
//            description = "선택한 챕터의 첫 번째 강의 러닝 스페이스로 입장합니다. 학습 진행 정보(progress)가 포함됩니다."
//    )
//    @ApiResponses({
//            @ApiResponse(responseCode = "200", description = "입장 성공"),
//            @ApiResponse(responseCode = "404", description = "챕터 또는 강의를 찾을 수 없음")
//    })
//    @GetMapping("/chapters/{chapterId}/lectures/first")
//    public LectureEnterResponse enterFirstLecture(
//            @Parameter(description = "강좌 ID") @PathVariable
//            @Positive(message = "코스 ID는 1 이상의 양수여야 합니다.")
//            Long courseId,
//            @Parameter(description = "챕터 ID") @PathVariable
//            @Positive(message = "챕터 ID는 1 이상의 양수여야 합니다.")
//            Long chapterId,
//            @AuthenticationPrincipal LoginUserPrincipal principal) {
//        return chapterService.enterFirstLecture(courseId, chapterId, principal.user().id());
//    }

}

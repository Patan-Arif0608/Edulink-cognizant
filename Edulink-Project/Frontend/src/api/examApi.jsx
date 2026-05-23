import httpClient from "./httpClient";
import Endpoints from "../config/endpoints";

const examApi = {

  createExam: (formData) =>
    httpClient.post(Endpoints.exam.createExam, formData, {
      headers: { "Content-Type": "multipart/form-data" },
    }),

  gradeStudent: (payload) =>
    httpClient.post(Endpoints.exam.gradeStudent, payload),

  fetchExamSubmissions: (courseCode) =>
    httpClient.get(Endpoints.exam.examSubmissions(courseCode)),

  fetchSubmissionById: (id) =>
    httpClient.get(Endpoints.exam.submissionById(id)),

  fetchGradesByExam: ({ courseCode, examType }) =>
    httpClient.get(Endpoints.exam.gradesByExam, { params: { courseCode, examType } }),

  fetchGradesByCourse: (courseCode) =>
    httpClient.get(Endpoints.exam.gradesByCourse(courseCode)),

  resetAttempt: ({ courseCode, examType, rollNumber }) =>
    httpClient.delete(Endpoints.exam.resetAttempt, {
      params: { courseCode, examType, rollNumber },
    }),

  fetchExamsByCourseCode: (courseCode) =>
    httpClient.get(Endpoints.exam.examsByCourseCode(courseCode)),

  fetchTeacherExams: () =>
    httpClient.get(Endpoints.exam.teacherAllExams),


  fetchStudentExams: (courseCodes) =>
    httpClient.get(Endpoints.exam.studentExams, {
      params: { courseCodes },
      paramsSerializer: { indexes: null },
    }),

  fetchStudentGrades: () =>
    httpClient.get(Endpoints.exam.studentGrades),

  downloadExamQuestions: (examId) =>
    httpClient.get(Endpoints.exam.downloadExamQ(examId), {
      responseType: "blob",
    }),

  
  startExam: ({ examId, courseCode, examType }) =>
    httpClient.post(Endpoints.exam.startExam, { examId, courseCode, examType }),

  submitExam: (payload) =>
    httpClient.post(Endpoints.exam.submitExam, payload),
};

export default examApi;

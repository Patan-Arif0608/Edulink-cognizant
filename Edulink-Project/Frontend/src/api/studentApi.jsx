import httpClient from "./httpClient";
import Endpoints from "../config/endpoints";

const studentApi = {
  fetchEnrolledCourses: () =>
    httpClient.get(Endpoints.student.enrolledCourses),

  fetchAvailableCourses: () =>
    httpClient.get(Endpoints.student.availableCourses),

  enrollCourse: (courseCode) =>
    httpClient.post(Endpoints.student.enrollCourse, { courseCode }),

  fetchMaterials: (courseCode) =>
    httpClient.get(Endpoints.student.materials(courseCode)),

  downloadMaterial: (fileId) =>
    httpClient.get(Endpoints.student.downloadMaterial(fileId), {
      responseType: "blob",
    }),

  fetchAssignments: (courseCode) =>
    httpClient.get(Endpoints.student.assignments(courseCode)),
                    
  uploadSubmission: (formData) =>
    httpClient.post(Endpoints.student.uploadSubmission, formData, {
      headers: { "Content-Type": "multipart/form-data" },
    }),

             
  uploadSubmissionLegacy: (payload) =>
    httpClient.post(Endpoints.student.uploadSubmissionLegacy, payload),

  fetchGrades: () =>
    httpClient.get(Endpoints.exam.studentGrades),

  fetchAssignmentGrades: () =>
    httpClient.get(Endpoints.student.myAssignmentGrades),

  fetchAttendance: () =>
    httpClient.get(Endpoints.attendance.studentAttendance),

  createProfile: (payload) =>
    httpClient.post(Endpoints.student.createProfile, payload),
};

export default studentApi;

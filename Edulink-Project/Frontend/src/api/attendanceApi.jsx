import httpClient from "./httpClient";
import Endpoints from "../config/endpoints";

const attendanceApi = {
 
  markAttendance: (payload) =>
    httpClient.post(Endpoints.attendance.markAttendance, payload),

  markAttendanceBulk: (payload) =>
    httpClient.post(Endpoints.attendance.markAttendanceBulk, payload),

  fetchClassAttendance: ({ courseId, date }) =>
    httpClient.get(Endpoints.attendance.teacherClassAttendance, {
      params: { courseId, date },
    }),

  fetchStudentAttendance: () =>
    httpClient.get(Endpoints.attendance.studentAttendance),

  fetchAdminReport: (params) =>
    httpClient.get(Endpoints.attendance.adminReport, { params }),
};

export default attendanceApi;

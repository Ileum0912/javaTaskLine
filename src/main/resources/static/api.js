/**
 * Mock API Module
 * 실제 백엔드 연동 전, 프론트엔드에서 비동기 통신(DB 통신)을 시뮬레이션하기 위한 모듈입니다.
 */

const mockDB = {
    dashboardStats: {
        total: 124,
        todo: 45,
        inProgress: 24,
        done: 55
    },
    userProjects: [
        { id: 1, name: "프론트엔드 리팩토링", progress: 65, dueDate: "10월 15일" },
        { id: 2, name: "디자인 시스템 구축", progress: 30, dueDate: "9월 30일" },
        { id: 3, name: "사용자 인증 모듈 개발", progress: 85, dueDate: "10월 5일" }
    ],
    userProfile: {
        id: "frontend_dev_1",
        name: "김프론트",
        role: "시니어 프론트엔드 개발자",
        email: "frontend@company.com",
        joinDate: "2024년 3월 15일",
        avatarUrl: "https://ui-avatars.com/api/?name=김프론트&background=8b5cf6&color=fff&size=200"
    }
};

const api = {
    /**
     * 로그인 API 시뮬레이션
     * @param {string} id 
     * @param {string} password 
     * @returns {Promise<Object>}
     */
    async login(id, password) {
        return new Promise((resolve, reject) => {
            setTimeout(() => {
                if (id && password) {
                    resolve({
                        status: 200,
                        message: '로그인 성공',
                        data: {
                            token: 'mock-jwt-token-12345',
                            userId: id
                        }
                    });
                } else {
                    reject(new Error('아이디와 비밀번호를 입력해주세요.'));
                }
            }, 800); // 네트워크 지연 시뮬레이션
        });
    },

    /**
     * 회원가입 API 시뮬레이션
     * @param {string} email 
     * @param {string} id 
     * @param {string} password 
     * @returns {Promise<Object>}
     */
    async signup(email, id, password) {
        return new Promise((resolve, reject) => {
            setTimeout(() => {
                if (email && id && password) {
                    resolve({
                        status: 201,
                        message: '회원가입 완료',
                        data: {
                            userId: id,
                            email: email
                        }
                    });
                } else {
                    reject(new Error('모든 정보를 입력해주세요.'));
                }
            }, 800);
        });
    },

    /**
     * 대시보드 통계 데이터 로드 시뮬레이션
     * @returns {Promise<Object>}
     */
    async getDashboardStats() {
        return new Promise((resolve) => {
            setTimeout(() => {
                resolve({
                    status: 200,
                    data: mockDB.dashboardStats
                });
            }, 1000);
        });
    },

    /**
     * 사용자 담당 프로젝트 진척도 데이터 로드 시뮬레이션
     * @returns {Promise<Object>}
     */
    async getUserProjectsProgress() {
        return new Promise((resolve) => {
            setTimeout(() => {
                resolve({
                    status: 200,
                    data: mockDB.userProjects
                });
            }, 800);
        });
    },

    /**
     * 사용자 프로필 정보 로드 시뮬레이션
     * @returns {Promise<Object>}
     */
    async getUserProfile() {
        return new Promise((resolve) => {
            setTimeout(() => {
                resolve({
                    status: 200,
                    data: mockDB.userProfile
                });
            }, 500);
        });
    },

    /**
     * 사용자 프로필 정보 수정 시뮬레이션
     * @param {Object} updatedData 
     * @returns {Promise<Object>}
     */
    async updateUserProfile(updatedData) {
        return new Promise((resolve) => {
            setTimeout(() => {
                // mockDB 업데이트
                mockDB.userProfile = {
                    ...mockDB.userProfile,
                    ...updatedData
                };

                resolve({
                    status: 200,
                    message: "프로필이 성공적으로 수정되었습니다.",
                    data: mockDB.userProfile
                });
            }, 800);
        });
    },

    /**
     * 새 프로젝트 생성 시뮬레이션
     * @param {Object} projectData 
     * @returns {Promise<Object>}
     */
    async createProject(projectData) {
        return new Promise((resolve, reject) => {
            setTimeout(() => {
                if (!projectData.name) {
                    return reject(new Error("프로젝트 이름을 입력해주세요."));
                }
                const newProject = {
                    id: Date.now(),
                    name: projectData.name,
                    progress: 0,
                    dueDate: projectData.dueDate || "미정"
                };
                mockDB.userProjects.push(newProject);
                resolve({
                    status: 201,
                    message: "프로젝트가 생성되었습니다.",
                    data: newProject
                });
            }, 600);
        });
    },

    /**
     * 프로젝트 참여 시뮬레이션
     * @param {string} inviteCode 
     * @returns {Promise<Object>}
     */
    async joinProject(inviteCode) {
        return new Promise((resolve, reject) => {
            setTimeout(() => {
                if (!inviteCode) {
                    return reject(new Error("초대 코드를 입력해주세요."));
                }
                resolve({
                    status: 200,
                    message: "프로젝트에 성공적으로 참여했습니다.",
                    data: { id: 999, name: "새로 참여한 프로젝트", progress: 10, dueDate: "11월 1일" }
                });
            }, 600);
        });
    },

    /**
     * 팀원 초대 시뮬레이션
     * @param {string} email 
     * @param {string} projectId 
     * @returns {Promise<Object>}
     */
    async inviteTeamMember(email, projectId) {
        return new Promise((resolve, reject) => {
            setTimeout(() => {
                if (!email) {
                    return reject(new Error("초대할 이메일을 입력해주세요."));
                }
                resolve({
                    status: 200,
                    message: `${email} 님에게 초대 메일을 발송했습니다.`
                });
            }, 600);
        });
    }
};
async function loadProjects() {

    const response = await fetch('/api/projects');

    const projects = await response.json();

    const grid = document.getElementById('projects-grid');

    grid.innerHTML = '';

    projects.forEach(project => {

        grid.innerHTML += `
            <div class="glass-card project-card" onclick="goProjectDetail(${project.projectId})">

                <div class="project-header">
                    <span class="badge badge-running">
                        진행 중
                    </span>
                     
                </div>

                <div class="project-info">
                    <h3>${project.projectName}</h3>

                    <p>
                        ${project.description ?? ''}
                    </p>
                </div>

                <div class="project-footer">
                    <span class="due-date">
                        마감: ${project.dueDate ?? '미정'}
                    </span>

                    <button onclick="editProject(${project.projectId},
'${project.projectName}',
'${project.dueDate}')">
    수정
</button>

                    <button onclick="deleteProject(${project.projectId})">  삭제   </button>

                </div>

            </div>
        `;
    });
}

loadProjects();
async function deleteProject(projectId) {

    if (!confirm('정말 삭제하시겠습니까?')) {
        return;
    }

    const response = await fetch(
        '/projects/delete/' + projectId,
        {
            method: 'DELETE'
        }
    );

    const result = await response.text();

    alert(result);

    await loadProjects();
}
async function editProject(
    projectId,
    oldName,
    oldDueDate
) {

    const projectName =
        prompt('프로젝트 이름', oldName);

    if (!projectName) {
        return;
    }

    const dueDate =
        prompt('마감일', oldDueDate);

    if (!dueDate) {
        return;
    }

    const formData =
        new URLSearchParams();

    formData.append(
        'projectName',
        projectName
    );

    formData.append(
        'dueDate',
        dueDate
    );

    const response =
        await fetch(
            '/projects/update/' + projectId,
            {
                method: 'PUT',
                body: formData
            }
        );

    const result =
        await response.text();

    alert(result);

    await loadProjects();
}
function goProjectDetail(projectId) {
    location.href = '/projects/' + projectId;
}

window.goProjectDetail =    goProjectDetail;
window.loadProjects = loadProjects;
window.editProject = editProject;
window.deleteProject = deleteProject;

export default api;
